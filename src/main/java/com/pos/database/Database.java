package com.pos.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Quản lý kết nối JDBC qua Connection Pool (HikariCP).
 */
public final class Database {

    private static final HikariDataSource DATA_SOURCE = initDataSource();

    private Database() {
    }

    private static HikariDataSource initDataSource() {
        Properties props = new Properties();
        try (InputStream is = Database.class.getResourceAsStream("/db.properties")) {
            if (is == null) {
                throw new IllegalStateException("Không tìm thấy file src/main/resources/db.properties");
            }
            props.load(is);
        } catch (IOException e) {
            throw new IllegalStateException("Không đọc được db.properties: " + e.getMessage(), e);
        }

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(props.getProperty("db.url"));
        config.setUsername(props.getProperty("db.username"));
        config.setPassword(props.getProperty("db.password"));

        String schema = props.getProperty("db.schema");
        if (schema != null && !schema.isBlank()) {
            config.setSchema(schema.trim());
        }

        config.setMaximumPoolSize(10);
        return new HikariDataSource(config);
    }

    public static Connection getConnection() throws SQLException {
        return DATA_SOURCE.getConnection();
    }

    public static boolean testConnection() {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT 1");
             ResultSet rs = ps.executeQuery()) {
            return rs.next() && rs.getInt(1) == 1;
        } catch (SQLException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT VERSION()");
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                System.out.println("Kết nối MySQL thành công! Phiên bản: " + rs.getString(1));
            }
        } catch (Exception e) {
            System.err.println("Kết nối thất bại: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
