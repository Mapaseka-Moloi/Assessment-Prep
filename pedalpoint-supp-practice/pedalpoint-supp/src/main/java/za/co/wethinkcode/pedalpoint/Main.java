package za.co.wethinkcode.pedalpoint;

import za.co.wethinkcode.pedalpoint.rental.BikeKind;
import za.co.wethinkcode.pedalpoint.rental.Membership;
import za.co.wethinkcode.pedalpoint.rental.RentalRulesService;
import za.co.wethinkcode.pedalpoint.rental.Rider;

import java.io.File;
import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    private static final String DATABASE_FILE = "pedalpoint.db";

    public static void main(String[] args) throws SQLException {
        RentalRulesService rules = new RentalRulesService();
        Rider rider = new Rider("R-001", "Sipho Dlamini", 25, Membership.STUDENT);

        System.out.println("Can " + rider + " rent a city bike? " + rules.canRent(rider, BikeKind.CITY));
        System.out.println("Quote for 3 days: R" + rules.quote(rider, BikeKind.CITY, 3));

        new File(DATABASE_FILE).delete();
        try (Connection connection = Database.connect(DATABASE_FILE)) {
            DatabaseSchema.createSchema(connection);
            System.out.println("Database ready at " + DATABASE_FILE);
        }
    }
}
