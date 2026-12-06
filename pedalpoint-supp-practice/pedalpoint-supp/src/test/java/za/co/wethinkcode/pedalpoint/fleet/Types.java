package za.co.wethinkcode.pedalpoint.fleet;

/**
 * Until you add `extends Bike` and `implements Chargeable`, Java will not let the tests treat
 * your bikes as a Bike or a Chargeable. Converting through Object lets the whole project
 * compile before you start; the conversion only succeeds once your class hierarchy is right.
 */
final class Types {

    private Types() {
    }

    static Bike asBike(Object bike) {
        return (Bike) bike;
    }

    static Chargeable asChargeable(Object bike) {
        return (Chargeable) bike;
    }
}
