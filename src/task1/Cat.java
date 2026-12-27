package task1;

public class Cat extends Animal {
    private static int count;
    private final int appetite;
    private boolean full = false;
    public Cat(String name, int appetite) {
        super(validate(name, appetite), 200, 0);
        this.appetite = appetite;
        count++;
    }
    private static String validate(String name, int appetite) {
        if (appetite <= 0) throw new IllegalArgumentException("Аппетит должен быть положительным");
        return name;
    }
    public static int getCount() { return count; }
    public boolean isFull() { return full; }
    public String getName() { return name; }
    public void eat(Bowl bowl) {
        if (!full && bowl.takeFood(appetite)) full = true;
    }
}
