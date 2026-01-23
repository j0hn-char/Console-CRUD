import java.sql.Statement;
import java.sql.Connection;
import java.sql.SQLException;

public class TodoTable {
    public static void createTable() {
        String query = """
                CREATE TABLE IF NOT EXISTS todo(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                task TEXT NOT NULL,
                is_done INTEGER NOT NULL DEFAULT 0);
                """;

        try (Connection connection = Database.connect();
                Statement stmt = connection.createStatement()) {

            stmt.execute(query);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
