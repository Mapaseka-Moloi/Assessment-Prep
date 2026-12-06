package za.co.wethinkcode.pedalpoint;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseSchemaTest {

    private Connection connection;

    @BeforeEach
    void setUp() throws SQLException {
        connection = Database.connect(":memory:");
        DatabaseSchema.createSchema(connection);
        exec("PRAGMA foreign_keys = ON");
    }

    @AfterEach
    void tearDown() throws SQLException {
        connection.close();
    }

    private void exec(String sql) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }

    private void seedParents() throws SQLException {
        exec("INSERT INTO stations (id, station_code, name, suburb, capacity) VALUES (1, 'MAB-01', 'Maboneng Hub', 'Maboneng', 20)");
        exec("INSERT INTO stations (id, station_code, name, suburb, capacity) VALUES (2, 'MEL-01', 'Melville Hub', 'Melville', 15)");
        exec("INSERT INTO riders (id, email, full_name) VALUES (1, 'sipho@example.com', 'Sipho Dlamini')");
        exec("INSERT INTO bikes (id, bike_tag, kind, model, home_station_id) VALUES (1, 'CB-101', 'CITY', 'Trek Verve', 1)");
        exec("INSERT INTO bikes (id, bike_tag, kind, model, home_station_id) VALUES (2, 'EB-204', 'EBIKE', 'Giant Explore', 1)");
    }

    // --- columns and types ---

    @Test
    void stationsColumns() throws SQLException {
        assertEquals(Map.of("id", "INTEGER", "station_code", "TEXT", "name", "TEXT",
                "suburb", "TEXT", "capacity", "INTEGER"), columnTypes("stations"));
    }

    @Test
    void ridersColumns() throws SQLException {
        assertEquals(Map.of("id", "INTEGER", "email", "TEXT", "full_name", "TEXT",
                "phone", "TEXT", "membership", "TEXT"), columnTypes("riders"));
    }

    @Test
    void bikesColumns() throws SQLException {
        assertEquals(Map.of("id", "INTEGER", "bike_tag", "TEXT", "kind", "TEXT", "model", "TEXT",
                "home_station_id", "INTEGER", "retired_on", "TEXT"), columnTypes("bikes"));
    }

    @Test
    void hiresColumns() throws SQLException {
        assertEquals(Map.of("id", "INTEGER", "rider_id", "INTEGER", "bike_id", "INTEGER",
                "pickup_station_id", "INTEGER", "return_station_id", "INTEGER",
                "picked_up_at", "TEXT", "returned_at", "TEXT", "total_charge", "REAL"), columnTypes("hires"));
    }

    // --- primary keys / NOT NULL ---

    @Test
    void everyTableHasIdAsPrimaryKey() throws SQLException {
        for (String table : List.of("stations", "riders", "bikes", "hires")) {
            assertEquals(true, columnFlags(table, "pk").get("id"), table + ".id should be the primary key");
        }
    }

    @Test
    void notNullColumnsAreExactlyAsSpecified() throws SQLException {
        assertEquals(Set.of("station_code", "name", "suburb", "capacity"), notNullColumns("stations"));
        assertEquals(Set.of("email", "full_name", "membership"), notNullColumns("riders"));
        assertEquals(Set.of("bike_tag", "kind", "model", "home_station_id"), notNullColumns("bikes"));
        assertEquals(Set.of("rider_id", "bike_id", "pickup_station_id", "picked_up_at"), notNullColumns("hires"));
    }

    // --- foreign keys ---

    @Test
    void bikesReferenceStations() throws SQLException {
        assertEquals(Set.of("home_station_id->stations.id"), foreignKeys("bikes"));
    }

    @Test
    void hiresHaveFourForeignKeys() throws SQLException {
        assertEquals(Set.of("rider_id->riders.id", "bike_id->bikes.id",
                "pickup_station_id->stations.id", "return_station_id->stations.id"), foreignKeys("hires"));
    }

    @Test
    void foreignKeysAreEnforced() throws SQLException {
        seedParents();
        assertThrows(SQLException.class, () -> exec(
                "INSERT INTO hires (rider_id, bike_id, pickup_station_id, picked_up_at) VALUES (99, 1, 1, '2026-12-01 08:00')"));
    }

    // --- UNIQUE ---

    @Test
    void uniqueColumnsAreDeclared() throws SQLException {
        assertTrue(uniqueColumns("stations").contains("station_code"));
        assertTrue(uniqueColumns("riders").contains("email"));
        assertTrue(uniqueColumns("bikes").contains("bike_tag"));
    }

    @Test
    void duplicateBikeTagIsRejected() throws SQLException {
        seedParents();
        assertThrows(SQLException.class, () -> exec(
                "INSERT INTO bikes (bike_tag, kind, model, home_station_id) VALUES ('CB-101', 'CITY', 'x', 1)"));
    }

    // --- CHECK and DEFAULT ---

    @Test
    void stationCapacityMustBePositive() throws SQLException {
        assertThrows(SQLException.class, () -> exec(
                "INSERT INTO stations (station_code, name, suburb, capacity) VALUES ('X-1', 'X', 'Y', 0)"));
        exec("INSERT INTO stations (station_code, name, suburb, capacity) VALUES ('X-2', 'X', 'Y', 1)");
    }

    @Test
    void bikeKindMustBeOneOfTheThree() throws SQLException {
        seedParents();
        assertThrows(SQLException.class, () -> exec(
                "INSERT INTO bikes (bike_tag, kind, model, home_station_id) VALUES ('T-1', 'SCOOTER', 'x', 1)"));
    }

    @Test
    void membershipMustBeValidAndDefaultsToCasual() throws SQLException {
        exec("INSERT INTO riders (email, full_name) VALUES ('a@b.c', 'A B')");
        try (Statement s = connection.createStatement();
             ResultSet rs = s.executeQuery("SELECT membership FROM riders WHERE email = 'a@b.c'")) {
            assertTrue(rs.next());
            assertEquals("CASUAL", rs.getString(1));
        }
        assertThrows(SQLException.class, () -> exec(
                "INSERT INTO riders (email, full_name, membership) VALUES ('c@d.e', 'C D', 'VIP')"));
    }

    @Test
    void returnCannotBeBeforePickup() throws SQLException {
        seedParents();
        assertThrows(SQLException.class, () -> exec(
                "INSERT INTO hires (rider_id, bike_id, pickup_station_id, return_station_id, picked_up_at, returned_at) "
                        + "VALUES (1, 1, 1, 2, '2026-12-01 10:00', '2026-12-01 09:00')"));
    }

    @Test
    void openHiresMayHaveNullReturnFields() throws SQLException {
        seedParents();
        exec("INSERT INTO hires (rider_id, bike_id, pickup_station_id, picked_up_at) VALUES (1, 1, 1, '2026-12-01 08:00')");
    }

    @Test
    void totalChargeCannotBeNegative() throws SQLException {
        seedParents();
        assertThrows(SQLException.class, () -> exec(
                "INSERT INTO hires (rider_id, bike_id, pickup_station_id, return_station_id, picked_up_at, returned_at, total_charge) "
                        + "VALUES (1, 1, 1, 1, '2026-12-01 08:00', '2026-12-01 09:00', -5)"));
    }

    // --- stretch: only one open hire per bike ---

    @Test
    void aBikeCannotHaveTwoOpenHiresButMayHaveManyClosedOnes() throws SQLException {
        seedParents();
        exec("INSERT INTO hires (rider_id, bike_id, pickup_station_id, return_station_id, picked_up_at, returned_at, total_charge) "
                + "VALUES (1, 1, 1, 1, '2026-11-01 08:00', '2026-11-01 17:00', 80)");
        exec("INSERT INTO hires (rider_id, bike_id, pickup_station_id, return_station_id, picked_up_at, returned_at, total_charge) "
                + "VALUES (1, 1, 1, 2, '2026-11-02 08:00', '2026-11-02 17:00', 80)");
        exec("INSERT INTO hires (rider_id, bike_id, pickup_station_id, picked_up_at) VALUES (1, 1, 1, '2026-12-01 08:00')");
        assertThrows(SQLException.class, () -> exec(
                "INSERT INTO hires (rider_id, bike_id, pickup_station_id, picked_up_at) VALUES (1, 1, 2, '2026-12-02 08:00')"));
    }

    // --- helpers ---

    private Map<String, String> columnTypes(String table) throws SQLException {
        Map<String, String> types = new HashMap<>();
        try (Statement s = connection.createStatement(); ResultSet rs = s.executeQuery("PRAGMA table_info(" + table + ")")) {
            while (rs.next()) {
                types.put(rs.getString("name"), rs.getString("type").toUpperCase());
            }
        }
        return types;
    }

    private Map<String, Boolean> columnFlags(String table, String flag) throws SQLException {
        Map<String, Boolean> flags = new HashMap<>();
        try (Statement s = connection.createStatement(); ResultSet rs = s.executeQuery("PRAGMA table_info(" + table + ")")) {
            while (rs.next()) {
                flags.put(rs.getString("name"), rs.getInt(flag) > 0);
            }
        }
        return flags;
    }

    private Set<String> notNullColumns(String table) throws SQLException {
        Set<String> cols = new HashSet<>();
        try (Statement s = connection.createStatement(); ResultSet rs = s.executeQuery("PRAGMA table_info(" + table + ")")) {
            while (rs.next()) {
                if (rs.getInt("notnull") > 0 && rs.getInt("pk") == 0) {
                    cols.add(rs.getString("name"));
                }
            }
        }
        return cols;
    }

    private Set<String> foreignKeys(String table) throws SQLException {
        Set<String> keys = new HashSet<>();
        try (Statement s = connection.createStatement(); ResultSet rs = s.executeQuery("PRAGMA foreign_key_list(" + table + ")")) {
            while (rs.next()) {
                keys.add(rs.getString("from") + "->" + rs.getString("table") + "." + rs.getString("to"));
            }
        }
        return keys;
    }

    private List<String> uniqueColumns(String table) throws SQLException {
        List<String> indexes = new ArrayList<>();
        try (Statement s = connection.createStatement(); ResultSet rs = s.executeQuery("PRAGMA index_list(" + table + ")")) {
            while (rs.next()) {
                if (rs.getInt("unique") == 1 && !"pk".equals(rs.getString("origin"))) {
                    indexes.add(rs.getString("name"));
                }
            }
        }
        List<String> columns = new ArrayList<>();
        for (String index : indexes) {
            try (Statement s = connection.createStatement(); ResultSet rs = s.executeQuery("PRAGMA index_info('" + index + "')")) {
                while (rs.next()) {
                    columns.add(rs.getString("name"));
                }
            }
        }
        return columns;
    }
}
