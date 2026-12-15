
public class Main {

    public static void main(String[] args) {

        PetriDish dish = new PetriDish("My Petri Lab", 12);

        Microbe m1 = new Microbe("Aisha", "E.coli", 100, 1.0);
        Microbe m2 = new Microbe("Bob", "E.coli", 85, 0.5);
        Microbe m3 = new Microbe("Tiny", "Bacillus", 50, 1.5);
        Microbe m4 = new Microbe("Max", "Bacillus", 60, 2.0);
        Microbe m5 = new Microbe("Big", "E.coli", 10, 10.0);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);

        System.out.println("Invalid microbe:");
        System.out.println(invalid);

        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        for (int i = 1; i <= 8; i++) {

            System.out.println("\n========== TICK " + i + " ==========");

            if (i == 3 || i == 5)
                dish.feedAll(20);

            int daughters = dish.tick();

            System.out.println("New daughters: " + daughters);

            dish.printReport();

            dish.removeDead();
        }

        System.out.println("\n========== FINAL REPORT ==========");

        System.out.println(dish);

        System.out.println("Strongest microbe: " + dish.strongest());

        System.out.println("Average energy: " + dish.averageEnergy());
    }
}
