package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = new Membership[4];

        try {
            memberships[0] = new BasicMembership("Asha", 3);
            memberships[1] = new BasicMembership("Ravi");
            memberships[2] = new PremiumMembership("Meera", 6);
            memberships[3] = new PremiumMembership("Karan", 12);

            for (Membership membership : memberships) {
                System.out.println("Created: " + membership.receipt());
            }
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
            return;
        }

        try {
            Membership rejected = new BasicMembership("Tina", 0);
            System.out.println("Unexpected membership: " + rejected.receipt());
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        handleFreeze(memberships[2], 20);
        handleFreeze(memberships[2], 15);
        handleFreeze(memberships[3], 30);
        handleFreeze(memberships[0], 10);

        double totalFees = 0;
        for (Membership membership : memberships) {
            totalFees += membership.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.printf("Total fees: Rs. %.2f%n", totalFees);
    }

    private static void handleFreeze(Membership membership, int days) {
        if (membership == null) {
            return;
        }

        if (membership instanceof Freezable freezable) {
            try {
                freezable.freeze(days);
                System.out.println(membership.getName() + ": frozen "
                        + freezable.getFrozenDays() + " day(s)");
            } catch (FreezeLimitException e) {
                System.out.println(membership.getName() + ": " + e.getMessage());
            }
        } else {
            System.out.println(membership.getName()
                    + ": freezing not available for " + membership.type());
        }
    }
}
