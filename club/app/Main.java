package club.app;

import club.model.BasicMembership;
import club.model.Freezable;
import club.model.FreezeLimitException;
import club.model.InvalidDurationException;
import club.model.Membership;
import club.model.PremiumMembership;

public class Main {
    public static void main(String[] args) {
        Membership[] memberships = {
            new BasicMembership("Asha", 3),
            new BasicMembership("Ravi"),
            new PremiumMembership("Meera", 6),
            new PremiumMembership("Karan", 12)
        };

        for (Membership m : memberships) {
            System.out.println("Created: " + m.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        Membership[] freezeMembers = {
            memberships[2],
            memberships[2],
            memberships[3],
            memberships[0]
        };
        int[] freezeDays = { 20, 15, 30, 10 };

        for (int i = 0; i < freezeMembers.length; i++) {
            Membership m = freezeMembers[i];
            int days = freezeDays[i];
            if (m instanceof Freezable f) {
                try {
                    f.freeze(days);
                    System.out.println(m.getName() + ": frozen " + days + " day(s)");
                } catch (FreezeLimitException e) {
                    System.out.println(m.getName() + ": " + e.getMessage());
                }
            } else {
                System.out.println(m.getName() + ": freezing not available for " + m.type());
            }
        }

        double totalFees = 0;
        for (Membership m : memberships) {
            totalFees += m.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", totalFees));
    }
}
