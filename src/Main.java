public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 12);

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        dish.add(invalid);

        dish.add(new Microbe("Meruyert", "E.coli", 70, 1.0));
        dish.add(new Microbe("Truck", "E.coli", 90, 1.0));
        dish.add(new Microbe("Yerke", "Yeast", 60, 2.0));
        dish.add(new Microbe("Medina", "Yeast", 30, 0.5));
        dish.add(new Microbe("Bizhan", "Yeast", 20, 5.0));
        dish.add(new Microbe("Oust", "Bacillus", 85, 1.5));

        dish.printReport();

        for (int t = 1; t <= 10; t++) {
            if (t <= 3) {
                dish.feedAll(15);
                System.out.println("(fed 15 to everyone)");
            }
            int daughters = dish.tick();
            System.out.println("Tick " + t + ": " + daughters + " new daughters");
            dish.printReport();
            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println("Removed dead: " + removed);
            }
        }

        System.out.println();
        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + String.format("%.1f", dish.averageEnergy()));
    }
}
