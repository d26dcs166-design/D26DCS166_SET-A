package club.app;

import club.model.*;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Membership[] members = {
            new BasicMembership("Asha", 3),
            new BasicMembership("Ravi"),
            new PremiumMembership("Meera", 6),
            new PremiumMembership("Karan", 12)
        };

        for (Membership member : members) {
            System.out.println("Created: " + member.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        // Array indexes: Asha = 0, Ravi = 1, Meera = 2, Karan = 3
        int[] memberIndex = {2, 2, 3, 0};
        int[] days = {20, 15, 30, 10};

        for (int i = 0; i < days.length; i++) {
            Membership member = members[memberIndex[i]];
            String prefix = member.getName() + ": ";

            if (member instanceof Freezable freezable) {
                try {
                    freezable.freeze(days[i]);
                    System.out.println(prefix + "frozen " + days[i] + " day(s)");
                } catch (FreezeLimitException e) {
                    System.out.println(prefix + e.getMessage());
                }
            } else {
                System.out.println(prefix + "freezing not available for " + member.type());
            }
        }

        double total = 0;
        for (Membership member : members) {
            total += member.totalFee();
        }

        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.printf(Locale.ROOT, "Total fees: Rs. %.2f%n", total);
    }
}