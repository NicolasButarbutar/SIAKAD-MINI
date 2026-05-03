package repository;

import model.MataKuliah;
import util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MataKuliahRepository {

    public void save(MataKuliah mk) {
        String sql = "INSERT INTO mata_kuliah (kode_mk, nama_mk, sks, semester) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, mk.getKodeMk());
            pstmt.setString(2, mk.getNamaMk());
            pstmt.setInt(3, mk.getSks());
            pstmt.setInt(4, mk.getSemester());

            pstmt.executeUpdate();
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) mk.setId(rs.getLong(1));
        } catch (SQLException e) {
            System.err.println("Error menyimpan mata kuliah: " + e.getMessage());
        }
    }

    public List<MataKuliah> findAll() {
        List<MataKuliah> list = new ArrayList<>();
        String sql = "SELECT * FROM mata_kuliah ORDER BY semester, kode_mk";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                MataKuliah mk = new MataKuliah();
                mk.setId(rs.getLong("id"));
                mk.setKodeMk(rs.getString("kode_mk"));
                mk.setNamaMk(rs.getString("nama_mk"));
                mk.setSks(rs.getInt("sks"));
                mk.setSemester(rs.getInt("semester"));
                list.add(mk);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}