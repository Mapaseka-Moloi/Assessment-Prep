package za.co.wethinkcode.pedalpoint.rental;

public class Rider {

    private final String riderId;
    private final String name;
    private final int age;
    private final Membership membership;
    private boolean verified;
    private boolean depositPaid;
    private double outstandingFines;

    public Rider(String riderId, String name, int age, Membership membership) {
        this.riderId = riderId;
        this.name = name;
        this.age = age;
        this.membership = membership;
        this.verified = true;
    }

    public String getRiderId() {
        return riderId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Membership getMembership() {
        return membership;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }

    public boolean isDepositPaid() {
        return depositPaid;
    }

    public void setDepositPaid(boolean depositPaid) {
        this.depositPaid = depositPaid;
    }

    public double getOutstandingFines() {
        return outstandingFines;
    }

    public void setOutstandingFines(double outstandingFines) {
        this.outstandingFines = outstandingFines;
    }

    @Override
    public String toString() {
        return name + " (" + riderId + ", " + membership + ")";
    }
}
