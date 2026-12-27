package task1;

public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog("Бобик");
        Cat[] cats = {new Cat("Барсик", 15), new Cat("Мурзик", 20), new Cat("Рыжик", 10)};
        dog.run(150);
        dog.run(501);
        dog.swim(10);
        dog.swim(11);
        cats[0].run(200);
        cats[0].run(201);
        cats[0].swim(5);
        Bowl bowl = new Bowl(30);
        feedCats(cats, bowl);
        System.out.println("Добавляем 20 единиц еды.");
        bowl.addFood(20);
        feedCats(cats, bowl);
        System.out.println("Котов: " + Cat.getCount());
        System.out.println("Собак: " + Dog.getCount());
        System.out.println("Животных: " + Animal.getCount());
    }
    private static void feedCats(Cat[] cats, Bowl bowl) {
        for (Cat cat : cats) {
            cat.eat(bowl);
            System.out.println(cat.getName() + ": " + (cat.isFull() ? "сыт" : "голоден"));
        }
        System.out.println("Осталось еды: " + bowl.getFood());
    }
}
