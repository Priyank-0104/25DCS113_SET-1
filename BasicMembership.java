package club.model;

public class BasicMembership extends Membership {
    public BasicMembership(String name) throws InvalidDurationException {
        this(name, 1);
    }

    public BasicMembership(String name, int months) throws InvalidDurationException {
        super(name, months);
    }

    @Override
    public String type() {
        return "BASIC";
    }

    @Override
    protected double monthlyFee() {
        return 1000;
    }
}
