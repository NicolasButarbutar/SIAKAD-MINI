package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {

    private static final String URL = "jdbc:sqlite:database/siakad.db";

    public static Connection getConnection() throws SQLException {
        try {
            // Memuat driver secara manual untuk memastikan JDBC ditemukan
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver tidak ditemukan: " + e.getMessage());
        }
        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {
        String mahasiswa = "CREATE TABLE IF NOT EXISTS mahasiswa (id INTEGER PRIMARY KEY AUTOINCREMENT, nim TEXT UNIQUE NOT NULL, nama TEXT NOT NULL, email TEXT, jurusan TEXT, angkatan INTEGER);";
        String mataKuliah = "CREATE TABLE IF NOT EXISTS mata_kuliah (id INTEGER PRIMARY KEY AUTOINCREMENT, kode_mk TEXT UNIQUE NOT NULL, nama_mk TEXT NOT NULL, sks INTEGER NOT NULL, semester INTEGER);";
        String krs = "CREATE TABLE IF NOT EXISTS krs (id INTEGER PRIMARY KEY AUTOINCREMENT, mahasiswa_id INTEGER, mata_kuliah_id INTEGER, nilai REAL, tahun_akademik TEXT, semester_aktif INTEGER);";

        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute(mahasiswa);
            stmt.execute(mataKuliah);
            stmt.execute(krs);
            System.out.println("✅ Database SQLite berhasil dibuat.");
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
} 