package repository;

import model.Mahasiswa;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MahasiswaRepository {

    public void save(Mahasiswa m) {
        String sql = "INSERT INTO mahasiswa (nim, nama, email, jurusan, angkatan) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, m.getNim());
            pstmt.setString(2, m.getNama());
            pstmt.setString(3, m.getEmail());
            pstmt.setString(4, m.getJurusan());
            pstmt.setInt(5, m.getAngkatan());

            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                m.setId(rs.getLong(1));
            }
            System.out.println("Mahasiswa disimpan dengan ID: " + m.getId());
        } catch (SQLException e) {
            System.err.println("Error menyimpan mahasiswa: " + e.getMessage());
        }
    }

    public List<Mahasiswa> findAll() {
        List<Mahasiswa> list = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa ORDER BY nama";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Mahasiswa m = new Mahasiswa();
                m.setId(rs.getLong("id"));
                m.setNim(rs.getString("nim"));
                m.setNama(rs.getString("nama"));
                m.setEmail(rs.getString("email"));
                m.setJurusan(rs.getString("jurusan"));
                m.setAngkatan(rs.getInt("angkatan"));
                list.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Optional<Mahasiswa> findByNim(String nim) {
        String sql = "SELECT * FROM mahasiswa WHERE nim = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nim);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                Mahasiswa m = new Mahasiswa();
                m.setId(rs.getLong("id"));
                m.setNim(rs.getString("nim"));
                m.setNama(rs.getString("nama"));
                m.setEmail(rs.getString("email"));
                m.setJurusan(rs.getString("jurusan"));
                m.setAngkatan(rs.getInt("angkatan"));
                return Optional.of(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }
}