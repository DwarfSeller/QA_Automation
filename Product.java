// Задание 1. Каждый объект хранит данные одного товара.
public class Product {
    private final String name;
    private final String productionDate;
    private final String manufacturer;
    private final String country;
    private final int price;
    private final boolean reserved;

    public Product(String name, String productionDate, String manufacturer,
                   String country, int price, boolean reserved) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.country = country;
        this.price = price;
        this.reserved = reserved;
    }

    public void printInfo() {
        System.out.println("Название: " + name);
        System.out.println("Дата производства: " + productionDate);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна происхождения: " + country);
        System.out.println("Цена: " + price + " руб.");
        System.out.println("Забронирован: " + (reserved ? "да" : "нет"));
        System.out.println();
    }
}
