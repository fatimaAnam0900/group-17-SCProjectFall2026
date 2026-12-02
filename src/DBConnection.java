import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// DBConnection gives every DAO class a connection to the MySQL database.
// Wamp defaults: host localhost, port 3306, user root, empty password.
// If your Wamp MySQL uses port 3307, change PORT below.
public class DBConnection {

    private static final String HOST = "localhost";
    private static final String PORT = "3306";
    private static final String DATABASE = "finance_tracking";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Wamp root password is empty by default

    private static final String URL =
        "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE
        + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    // Opens a new connection. The caller must close it (use try-with-resources).
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
