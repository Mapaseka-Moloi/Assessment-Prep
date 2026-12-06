package za.co.wethinkcode.pedalpoint;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseSchema {

    private DatabaseSchema() {
    }

    public static void createSchema(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            // TODO (Q5.2): create the tables and the index, in an order that respects the foreign keys
        }
    }
}
