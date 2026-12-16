public class Main {
    public static void main(String[] args) {
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input microbe: " + invalid);
        System.out.println();
        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Adlet", "E.coli", 70, 1.0));
        dish.add(new Microbe("Sayan", "E.coli", 85, 1.0));
        dish.add(new Microbe("BigFriend", "Bacillus", 35, 4.0));
        dish.add(new Microbe("Friend", "Bacillus", 60, 0.5));
        dish.add(new Microbe("Amangeldy", "Streptococcus"));

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 8; t++) {
            if (t <= 2) {
                dish.feedAll(20);
            }
            int born = dish.tick();
            System.out.println("New daughters born: " + born);
            dish.printReport();

            if (t == 8) {
                int removed = dish.removeDead();
                System.out.println("Removed dead microbes: " + removed);
            }
            System.out.println();
        }

        System.out.println("=== FINAL SUMMARY ===");
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}