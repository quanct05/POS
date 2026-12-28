package com.pos.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.jdbi.v3.core.Jdbi;
import org.jdbi.v3.sqlobject.SqlObjectPlugin;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Khởi tạo Connection Pool (HikariCP) và Jdbi 3 dùng chung toàn ứng dụng.
 */
public final class Database {

    private static final Jdbi JDBI = initJdbi();

    private Database() {
    }

    private static Jdbi initJdbi() {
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
        config.setMaximumPoolSize(10);

        Jdbi jdbi = Jdbi.create(new HikariDataSource(config));
        jdbi.installPlugin(new SqlObjectPlugin());
        return jdbi;
    }

    public static Jdbi getJdbi() {
        return JDBI;
    }

    public static boolean testConnection() {
        try {
            Integer result = JDBI.withHandle(handle -> handle.createQuery("SELECT 1").mapTo(Integer.class).one());
            return result != null && result == 1;
        } catch (Exception e) {
            return false;
        }
    }

    public static void main(String[] args) {
        try {
            String version = getJdbi()
                    .withHandle(handle -> handle.createQuery("SELECT version()").mapTo(String.class).one());
            System.out.println("Kết nối DB thành công! Phiên bản: " + version);
        } catch (Exception e) {
            System.err.println("Kết nối thất bại: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
