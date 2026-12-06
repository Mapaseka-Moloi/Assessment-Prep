package za.co.wethinkcode.pedalpoint.rental;

public class RentalRulesService {

    public boolean canRent(Rider rider, BikeKind kind) {
        if (rider.isVerified() && rider.getAge() >= 16 && rider.getOutstandingFines() <= 100 && (kind != BikeKind.EBIKE || (rider.getAge() >= 18 && rider.isDepositPaid())) && (kind != BikeKind.CARGO || (rider.getAge() >= 21 && (rider.getMembership() == Membership.MEMBER || rider.isDepositPaid())))) {
            return true;
        }
        return false;
    }

    public double quote(Rider rider, BikeKind kind, int days) {
        double total = 0;
        if (days > 0) {
            if (kind == BikeKind.CITY) {
                total = 80 * days;
                if (days >= 7) {
                    if (rider.getMembership() == Membership.STUDENT) {
                        total = total - total * 0.20;
                    } else {
                        if (rider.getMembership() == Membership.MEMBER) {
                            total = total - total * 0.20;
                        } else {
                            total = total - total * 0.20;
                        }
                    }
                } else {
                    if (rider.getMembership() == Membership.STUDENT) {
                        total = total - total * 0.15;
                    } else {
                        if (rider.getMembership() == Membership.MEMBER) {
                            total = total - total * 0.10;
                        }
                    }
                }
            } else {
                if (kind == BikeKind.EBIKE) {
                    total = 140 * days;
                    if (days >= 7) {
                        if (rider.getMembership() == Membership.STUDENT) {
                            total = total - total * 0.20;
                        } else {
                            if (rider.getMembership() == Membership.MEMBER) {
                                total = total - total * 0.20;
                            } else {
                                total = total - total * 0.20;
                            }
                        }
                    } else {
                        if (rider.getMembership() == Membership.STUDENT) {
                            total = total - total * 0.15;
                        } else {
                            if (rider.getMembership() == Membership.MEMBER) {
                                total = total - total * 0.10;
                            }
                        }
                    }
                } else {
                    total = 120 * days;
                    if (days >= 7) {
                        if (rider.getMembership() == Membership.STUDENT) {
                            total = total - total * 0.20;
                        } else {
                            if (rider.getMembership() == Membership.MEMBER) {
                                total = total - total * 0.20;
                            } else {
                                total = total - total * 0.20;
                            }
                        }
                    } else {
                        if (rider.getMembership() == Membership.STUDENT) {
                            total = total - total * 0.15;
                        } else {
                            if (rider.getMembership() == Membership.MEMBER) {
                                total = total - total * 0.10;
                            }
                        }
                    }
                }
            }
            if (rider.getOutstandingFines() > 0) {
                total = total + 25;
            }
            total = Math.round(total * 100.0) / 100.0;
        } else {
            throw new IllegalArgumentException("days must be positive");
        }
        return total;
    }
}
