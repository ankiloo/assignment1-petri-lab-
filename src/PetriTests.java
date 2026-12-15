public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // ---- normal cases ----
        Microbe bob = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe girl = bob.divide();
        check("normal: parent keeps half energy", bob.getEnergy() == 45);
        check("normal: daughter has parent's new energy", girl.getEnergy() == 45);
        check("normal: daughter name and generation", girl.getName().equals("Bob-g2") && girl.getGeneration() == 2);
        check("normal: metabolism of size 1.5 is 5", new Microbe("a", "b", 50, 1.5).metabolism() == 5);
        Microbe m1 = new Microbe("m", "s", 50, 1.0);
        m1.live();
        check("normal: live() burns 3 energy", m1.getEnergy() == 47);
        PetriDish d = new PetriDish("D", 3);
        check("normal: add() works and count grows", d.add(new Microbe("x", "y")) && d.getCount() == 1);
        check("normal: eat adds energy", m1.eat(10) && m1.getEnergy() == 57);

        // ---- boundary cases ----
        check("boundary: energy 0 is valid", new Microbe("a", "b", 0, 1.0).getEnergy() == 0);
        check("boundary: energy 100 is valid", new Microbe("a", "b", 100, 1.0).getEnergy() == 100);
        check("boundary: size 0.5 and 10.0 valid",
                new Microbe("a", "b", 50, 0.5).getSize() == 0.5 && new Microbe("a", "b", 50, 10.0).getSize() == 10.0);
        Microbe hungry = new Microbe("h", "s", 50, 1.0);
        hungry.eat(Integer.MAX_VALUE);
        check("boundary: huge food caps energy at 100", hungry.getEnergy() == 100);
        check("boundary: canDivide at exactly 80", new Microbe("a", "b", 80, 1.0).canDivide());
        check("boundary: cannot divide at 79", !new Microbe("a", "b", 79, 1.0).canDivide());
        Microbe weak = new Microbe("w", "s", 2, 1.0);
        weak.live();
        check("boundary: energy goes to 0 and microbe dies", weak.getEnergy() == 0 && !weak.isAlive());
        PetriDish full = new PetriDish("F", 1);
        full.add(new Microbe("a", "b"));
        check("boundary: full dish rejects add", !full.add(new Microbe("c", "d")));

        // ---- invalid cases ----
        Microbe bad = new Microbe("  ", null, 500, -3);
        check("invalid: blank name becomes microbe", bad.getName().equals("microbe"));
        check("invalid: null species becomes unknown", bad.getSpecies().equals("unknown"));
        check("invalid: energy 500 becomes 50, size -3 becomes 1.0", bad.getEnergy() == 50 && bad.getSize() == 1.0);
        check("invalid: setSize(NaN) rejected", !bad.setSize(Double.NaN) && bad.getSize() == 1.0);
        check("invalid: setName(null) rejected", !bad.setName(null) && bad.getName().equals("microbe"));
        check("invalid: eat(-5) rejected", !bad.eat(-5) && bad.getEnergy() == 50);
        check("invalid: add(null) rejected", !d.add(null));
        check("invalid: get(99) returns null", d.get(99) == null);
        check("invalid: capacity 500 becomes 10", new PetriDish("", 500).getCapacity() == 10);
        check("invalid: blank label becomes dish", new PetriDish("   ", 5).getLabel().equals("dish"));

        // ---- dish behaviour ----
        PetriDish t = new PetriDish("T", 10);
        t.add(new Microbe("a", "s", 90, 1.0));
        t.add(new Microbe("b", "s", 1, 1.0));
        int daughters = t.tick();
        check("tick: one daughter added", daughters == 1 && t.getCount() == 3);
        check("tick: one microbe died", t.countAlive() == 2);
        check("removeDead: removes 1 and compacts", t.removeDead() == 1 && t.getCount() == 2 && t.get(2) == null);

        System.out.println();
        System.out.println("passed: " + passed + ", failed: " + failed);
    }
}
