package repository;

import model.Krs;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KrsRepository {

    public void save(Krs krs) {
        String sql = "INSERT INTO krs (mahasiswa_id, mata_kuliah_id, tahun_akademik, semester_aktif) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setLong(1, krs.getMahasiswaId());
            pstmt.setLong(2, krs.getMataKuliahId());
            pstmt.setString(3, krs.getTahunAkademik());
            pstmt.setInt(4, krs.getSemesterAktif());

            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) krs.setId(rs.getLong(1));
        } catch (SQLException e) {
            System.err.println("Error save KRS: " + e.getMessage());
        }
    }

    public void updateNilai(Long krsId, Double nilai) {
        String sql = "UPDATE krs SET nilai = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, nilai);
            pstmt.setLong(2, krsId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error update nilai: " + e.getMessage());
        }
    }

    public List<Krs> findByMahasiswaId(Long mahasiswaId) {
        List<Krs> list = new ArrayList<>();
        String sql = """
            SELECT k.*, mk.kode_mk, mk.nama_mk 
            FROM krs k 
            JOIN mata_kuliah mk ON k.mata_kuliah_id = mk.id 
            WHERE k.mahasiswa_id = ?
            """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setLong(1, mahasiswaId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Krs k = new Krs();
                k.setId(rs.getLong("id"));
                k.setMahasiswaId(rs.getLong("mahasiswa_id"));
                k.setMataKuliahId(rs.getLong("mata_kuliah_id"));
                k.setNilai(rs.getDouble("nilai"));
                k.setTahunAkademik(rs.getString("tahun_akademik"));
                k.setSemesterAktif(rs.getInt("semester_aktif"));
                list.add(k);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public double hitungIpk(Long mahasiswaId) {
        String sql = "SELECT AVG(nilai) FROM krs WHERE mahasiswa_id = ? AND nilai IS NOT NULL";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, mahasiswaId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }
}