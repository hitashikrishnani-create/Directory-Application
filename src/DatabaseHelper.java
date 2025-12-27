import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseHelper {
    private static final String DB_URL = "jdbc:sqlite:contacts.db";

    // Get connection method
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    // Create table if not exists
    public static void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS contacts (" +
                "name TEXT PRIMARY KEY, " +    // Name unique for simplicity
                "phone TEXT NOT NULL, " +
                "email TEXT, " +
                "address TEXT)";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
