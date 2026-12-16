public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Microbe m1 = new Microbe("Bob", "E.coli");
        check("normal: short constructor sets defaults",
                m1.getName().equals("Bob")
                        && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 50
                        && m1.getSize() == 1.0
                        && m1.getGeneration() == 1
                        && m1.isAlive());

        Microbe m2 = new Microbe("Mid", "E.coli", 50, 1.5);
        check("normal: metabolism rounds up (1.5 -> 5)", m2.metabolism() == 5);

        Microbe parent = new Microbe("Bob", "E.coli", 90, 2.0);
        Microbe daughter = parent.divide();
        check("normal: divide splits energy and creates g2 daughter",
                daughter != null
                        && parent.getEnergy() == 45
                        && daughter.getName().equals("Bob-g2")
                        && daughter.getSpecies().equals("E.coli")
                        && daughter.getEnergy() == 45
                        && daughter.getSize() == 2.0
                        && daughter.getGeneration() == 2);

        PetriDish dish = new PetriDish("Lab", 5);
        Microbe a = new Microbe("A", "E.coli", 50, 1.0);
        Microbe b = new Microbe("B", "E.coli", 0, 1.0);
        Microbe c = new Microbe("C", "E.coli", 60, 1.0);
        dish.add(a);
        dish.add(b);
        dish.add(c);
        b.live();
        int removed = dish.removeDead();
        check("normal: removeDead compacts array and preserves order",
                removed == 1
                        && dish.getCount() == 2
                        && dish.get(0) == a
                        && dish.get(1) == c
                        && dish.get(2) == null);

        Microbe zero = new Microbe("Zero", "Bacillus", 0, 1.0);
        boolean aliveBefore = zero.isAlive();
        zero.live();
        check("boundary: energy 0 starts alive and dies on first live()",
                aliveBefore && !zero.isAlive() && zero.getEnergy() == 0);

        Microbe hungry = new Microbe("Hungry", "E.coli", 50, 1.0);
        boolean ateHuge = hungry.eat(Integer.MAX_VALUE);
        check("boundary: eat(Integer.MAX_VALUE) caps at 100 without overflow",
                ateHuge && hungry.getEnergy() == 100);

        Microbe odd = new Microbe("Odd", "E.coli", 81, 1.0);
        Microbe oddDaughter = odd.divide();
        Microbe under = new Microbe("Under", "E.coli", 79, 1.0);
        check("boundary: divide at 81 gives 40/40 and at 79 returns null",
                oddDaughter != null
                        && odd.getEnergy() == 40
                        && oddDaughter.getEnergy() == 40
                        && under.divide() == null);

        Microbe bounds = new Microbe("Bounds", "E.coli");
        check("boundary: setSize accepts exact 0.5 and 10.0",
                bounds.setSize(0.5) && bounds.getSize() == 0.5
                        && bounds.setSize(10.0) && bounds.getSize() == 10.0);

        Microbe bad = new Microbe("   ", null, -10, Double.NaN);
        check("invalid: constructor replaces blank, null, negative energy and NaN",
                bad.getName().equals("microbe")
                        && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50
                        && bad.getSize() == 1.0);

        Microbe guarded = new Microbe("Safe", "E.coli", 50, 2.0);
        check("invalid: setters reject blank name and NaN without changing fields",
                !guarded.setName("") && guarded.getName().equals("Safe")
                        && !guarded.setSize(Double.NaN) && guarded.getSize() == 2.0);

        Microbe eater = new Microbe("Eater", "E.coli", 50, 1.0);
        boolean eatZero = eater.eat(0);
        boolean eatNeg = eater.eat(-5);
        Microbe dead = new Microbe("Dead", "E.coli", 0, 1.0);
        dead.live();
        boolean deadEat = dead.eat(50);
        check("invalid: eat rejects <= 0 and dead microbe",
                !eatZero && !eatNeg && !deadEat && eater.getEnergy() == 50);

        PetriDish small = new PetriDish("   ", 1);
        boolean addNull = small.add(null);
        boolean addFirst = small.add(new Microbe("One", "E.coli"));
        boolean addSecond = small.add(new Microbe("Two", "E.coli"));
        check("invalid: dish rejects null, full add and out-of-range get()",
                small.getLabel().equals("dish")
                        && !addNull && addFirst && !addSecond
                        && small.get(-1) == null && small.get(5) == null);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}