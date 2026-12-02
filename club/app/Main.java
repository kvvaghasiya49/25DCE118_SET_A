public class Main {
    public static void main(String[] args) {
        Membership[] members = new Membership[4];
        members[0] = new BasicMembership("kr", 3);
        members[1] = new BasicMembership("kri");
        members[2] = new PremiumMembership("kris", 6);
        members[3] = new PremiumMembership("Krish", 12);

        for (Membership m : members) {
            System.out.println("Created: " + m.receipt());
        }

        try {
            new BasicMembership("Tina", 0);
        } catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        String[] names = { "kr", "kri", "Kris", "krish" };
        int[] days = { 20, 15, 30, 10 };

        for (int i = 0; i < names.length; i++) {
            for (Membership m : members) {
                if (m.getName().equals(names[i])) {
                    if (m instanceof Freezable) {
                        Freezable f = (Freezable) m;
                        try {
                            f.freeze(days[i]);
                            System.out.println(m.getName() + ": frozen " + f.getFrozenDays() + " day(s)");
                        } catch (FreezeLimitException e) {
                            System.out.println(m.getName() + ": " + e.getMessage());
                        }
                    } else {
                        System.out.println(m.getName() + ": freezing not available for " + m.type());
                    }
                }
            }
        }

        double total = 0;
        for (Membership m : members) {
            total = total + m.totalFee();
        }
        System.out.println("Memberships created: " + Membership.getCreated());
        System.out.println("Total fees: Rs. " + String.format("%.2f", total));
    }
}

// HERE NAME ARE CHANGE BUT THE VALUES ARE KEPT SAME AS TO GET Expected output
// (must match exactly).