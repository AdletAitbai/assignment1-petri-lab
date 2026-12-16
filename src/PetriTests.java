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
        check("normal: short constructor",
                m1.getName().equals("Bob")
                        && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 50
                        && m1.getSize() == 1.0
                        && m1.getGeneration() == 1
                        && m1.isAlive());

        Microbe m2 = new Microbe("Mid", "E.coli", 50, 1.5);
        check("normal: metabolism 1.5 -> 5", m2.metabolism() == 5);

        Microbe parent = new Microbe("Bob", "E.coli", 90, 2.0);
        Microbe daughter = parent.divide();
        check("normal: divide 90 -> 45",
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
        check("normal: removeDead order",
                removed == 1
                        && dish.getCount() == 2
                        && dish.get(0) == a
                        && dish.get(1) == c
                        && dish.get(2) == null);

        Microbe zero = new Microbe("Zero", "Bacillus", 0, 1.0);
        boolean aliveBefore = zero.isAlive();
        zero.live();
        check("boundary: zero energy dies on live",
                aliveBefore && !zero.isAlive() && zero.getEnergy() == 0);

        Microbe hungry = new Microbe("Hungry", "E.coli", 50, 1.0);
        boolean ate = hungry.eat(Integer.MAX_VALUE);
        check("boundary: eat MAX_VALUE caps at 100",
                ate && hungry.getEnergy() == 100);

        Microbe odd = new Microbe("Odd", "E.coli", 81, 1.0);
        Microbe oddDaughter = odd.divide();
        Microbe under = new Microbe("Under", "E.coli", 79, 1.0);
        check("boundary: divide 81 and 79",
                oddDaughter != null
                        && odd.getEnergy() == 40
                        && oddDaughter.getEnergy() == 40
                        && under.divide() == null);

        Microbe m3 = new Microbe("Test", "E.coli");
        check("boundary: setSize 0.5 and 10.0",
                m3.setSize(0.5) && m3.getSize() == 0.5
                        && m3.setSize(10.0) && m3.getSize() == 10.0);

        Microbe bad = new Microbe("   ", null, -10, Double.NaN);
        check("invalid: bad constructor inputs",
                bad.getName().equals("microbe")
                        && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50
                        && bad.getSize() == 1.0);

        Microbe safe = new Microbe("Safe", "E.coli", 50, 2.0);
        check("invalid: bad setters",
                !safe.setName("") && safe.getName().equals("Safe")
                        && !safe.setSize(Double.NaN) && safe.getSize() == 2.0);

        Microbe eater = new Microbe("Eater", "E.coli", 50, 1.0);
        boolean eatZero = eater.eat(0);
        boolean eatNeg = eater.eat(-5);
        Microbe dead = new Microbe("Dead", "E.coli", 0, 1.0);
        dead.live();
        boolean deadEat = dead.eat(50);
        check("invalid: eat <= 0 and dead",
                !eatZero && !eatNeg && !deadEat && eater.getEnergy() == 50);

        PetriDish small = new PetriDish("   ", 1);
        boolean addNull = small.add(null);
        boolean addFirst = small.add(new Microbe("One", "E.coli"));
        boolean addSecond = small.add(new Microbe("Two", "E.coli"));
        check("invalid: dish null, full, bad index",
                small.getLabel().equals("dish")
                        && !addNull && addFirst && !addSecond
                        && small.get(-1) == null && small.get(5) == null);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}