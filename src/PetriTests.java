public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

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
        //normal casses
        Microbe m1 = new Microbe("Alpha", "E.coli", 50, 2.0);
        check("normal constructor sets fields",
                m1.getName().equals("Alpha")
                        && m1.getSpecies().equals("E.coli")
                        && m1.getEnergy() == 50
                        && m1.getSize() == 2.0
                        && m1.getGeneration() == 1
                        && m1.isAlive());

        check("eat increases energy but metabolism reduces it",
                m1.eat(20) && m1.getEnergy() == 70 && m1.metabolism() == 6);

        PetriDish dish = new PetriDish("LabDish", 5);
        Microbe divider = new Microbe("Div", "S.aureus", 90, 1.0);
        dish.add(divider);
        int daughters = dish.tick();
        check("tick runs live and divide creating daughter",
                daughters == 1 && dish.getCount() == 2 && dish.getTickNumber() == 1);

        // Boundary cases
        Microbe edge = new Microbe("Edge", "E.coli", 0, 0.5);
        check("energy 0 stays alive until first live()",
                edge.getEnergy() == 0 && edge.isAlive() && edge.metabolism() == 2);
        edge.live();
        check("live() at 0 energy sets energy 0 and alive false",
                edge.getEnergy() == 0 && !edge.isAlive());

        Microbe capTest = new Microbe("Cap", "E.coli", 95, 10.0);
        check("eat caps energy at 100 without overflow",
                capTest.eat(Integer.MAX_VALUE) && capTest.getEnergy() == 100 && capTest.setSize(10.0));

        PetriDish minDish = new PetriDish("Min", 1);
        check("boundary dish capacity 1 accepts one microbe and rejects second",
                minDish.getCapacity() == 1 && minDish.add(new Microbe("A", "X")) && !minDish.add(new Microbe("B", "Y")));

        // Invalid cases
        Microbe bad = new Microbe(null, "  ", -10, Double.NaN);
        check("invalid constructor values replaced safely",
                bad.getName().equals("microbe")
                        && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50
                        && bad.getSize() == 1.0);

        check("setName rejects blank and setSize rejects NaN and out-of-range",
                !bad.setName("   ")
                        && !bad.setSize(Double.NaN)
                        && !bad.setSize(0.49)
                        && !bad.setSize(10.1));

        check("eat rejects negative/zero food and divide returns null below 80 energy",
                !bad.eat(0) && !bad.eat(-5) && bad.divide() == null);

        PetriDish badDish = new PetriDish("", 0);
        check("invalid dish label and capacity fall back to defaults",
                badDish.getLabel().equals("dish") && badDish.getCapacity() == 10 && badDish.get(99) == null);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
