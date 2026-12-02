package club.model;

public class PremiumMembership extends Membership implements Freezable {
    private int frozenDays = 0;

    public PremiumMembership(String name) throws InvalidDurationException {
        this(name, 1);
    }

    public PremiumMembership(String name, int months) throws InvalidDurationException {
        super(name, months);
    }

    @Override
    public String type() {
        return "PREMIUM";
    }

    @Override
    protected double monthlyFee() {
        return 2500;
    }

    @Override
    public double totalFee() {
        double total = super.totalFee();
        return months >= 6 ? total * 0.90 : total;
    }

    @Override
    public void freeze(int days) throws FreezeLimitException {
        if (days < 1) {
            throw new FreezeLimitException(
                    "Invalid freeze duration: " + days + " (allowed 1 or more)");
        }

        int daysLeft = MAX_FREEZE_DAYS - frozenDays;
        if (days > daysLeft) {
            throw new FreezeLimitException(
                    "Freeze limit exceeded: only " + daysLeft + " day(s) left");
        }
        frozenDays += days;
    }

    @Override
    public int getFrozenDays() {
        return frozenDays;
    }
}
