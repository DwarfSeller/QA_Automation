// Задание 3. Каждый аттракцион связан с конкретным парком.
public class Park {
    private final String name;

    public Park(String name) {
        this.name = name;
    }

    // Внутренний класс имеет доступ к названию парка.
    public class Attraction {
        private final String name;
        private final String workingHours;
        private final int price;

        public Attraction(String name, String workingHours, int price) {
            this.name = name;
            this.workingHours = workingHours;
            this.price = price;
        }

        public void printInfo() {
            System.out.println("Парк «" + Park.this.name + "» — " + name);
            System.out.println("Время работы: " + workingHours);
            System.out.println("Стоимость билета: " + price + " руб.");
            System.out.println();
        }
    }
}
