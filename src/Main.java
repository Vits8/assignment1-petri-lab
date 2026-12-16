public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 12);

        Microbe invalidSample = new Microbe("   ", "E.coli", 500, -3.0);
        System.out.println("Invalid sample created -> " + invalidSample);
        dish.add(invalidSample);

        Microbe m1 = new Microbe("Student", "E.coli", 85, 1.0);
        Microbe m2 = new Microbe("Spore", "B.subtilis", 60, 2.5);
        Microbe m3 = new Microbe("Coil", "E.coli", 40, 1.5);
        Microbe m4 = new Microbe("Titan", "B.subtilis", 30, 4.0);
        Microbe m5 = new Microbe("Spark", "E.coli", 75, 0.8);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        for (int t = 1; t <= 9; t++) {
            if (t == 1 || t == 2) {
                dish.feedAll(20);
            } else if (t == 4) {
                dish.feedAll(10);
            }
            int born = dish.tick();
            System.out.println("Tick " + dish.getTickNumber() + " finished, daughters added: " + born);
            dish.printReport();
            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println("Removed dead microbes: " + removed);
            }
        }

        System.out.println("--- Final Summary ---");
        System.out.println(dish.toString());
        Microbe top = dish.strongest();
        System.out.println("Strongest: " + (top != null ? top.toString() : "none"));
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
