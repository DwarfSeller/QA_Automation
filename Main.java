public class Main {
    public static void main(String[] args) {
        // Задание 2. Создаём массив и заполняем его пятью товарами.
        // Данные для примера условные.
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Южная Корея", 5599, true);
        productsArray[1] = new Product("iPhone 16 Pro", "12.03.2025",
                "Apple", "Китай", 4899, false);
        productsArray[2] = new Product("Xiaomi 15", "15.04.2025",
                "Xiaomi", "Китай", 2799, true);
        productsArray[3] = new Product("Huawei Pura 70", "20.05.2025",
                "Huawei", "Китай", 3299, false);
        productsArray[4] = new Product("Google Pixel 9", "10.06.2025",
                "Google", "Вьетнам", 3199, false);

        System.out.println("=== Товары ===");
        for (Product product : productsArray) {
            product.printInfo();
        }

        // Задание 3. Сначала создаём парк, затем его аттракционы.
        Park park = new Park("Сосновый бор");
        Park.Attraction[] attractions = {
            park.new Attraction("Колесо обозрения", "10:00–22:00", 15),
            park.new Attraction("Американские горки", "11:00–21:00", 20),
            park.new Attraction("Карусель", "10:00–20:00", 8)
        };

        System.out.println("=== Аттракционы ===");
        for (Park.Attraction attraction : attractions) {
            attraction.printInfo();
        }
    }
}
