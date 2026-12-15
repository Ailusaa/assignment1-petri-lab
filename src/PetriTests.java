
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

        // Normal tests

        Microbe m1 = new Microbe("Bob", "E.coli", 50, 1.0);

        check("normal constructor", m1.getEnergy() == 50);
        check("eat food", m1.eat(20) && m1.getEnergy() == 70);
        check("metabolism", m1.metabolism() == 3);
        check("set name", m1.setName("Alice") &&
                m1.getName().equals("Alice"));


        Microbe m2 = new Microbe("Tiny", "Bacillus", 0, 0.5);
        check("energy zero is valid", m2.getEnergy() == 0 &&
                m2.isAlive());

        Microbe m3 = new Microbe("Big", "E.coli", 100, 10.0);
        check("maximum energy is valid", m3.getEnergy() == 100);
        check("maximum size is valid", m3.getSize() == 10.0);
        check("minimum size is valid", m2.getSize() == 0.5);



        Microbe m4 = new Microbe("", "", 500, -3);

        check("invalid name", m4.getName().equals("microbe"));
        check("invalid species", m4.getSpecies().equals("unknown"));
        check("invalid energy", m4.getEnergy() == 50);
        check("invalid size", m4.getSize() == 1.0);

        check("blank name rejected", !m1.setName(" "));
        check("invalid size rejected", !m1.setSize(15.0));


        PetriDish dish = new PetriDish("Test Dish", 5);

        check("add microbe", dish.add(m1));
        check("dish count", dish.getCount() == 1);
        check("get microbe", dish.get(0) == m1);
        check("invalid index", dish.get(10) == null);

        System.out.println("\n========== TEST RESULTS ==========");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
