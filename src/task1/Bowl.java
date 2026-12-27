package task1;

public class Bowl {
    private int food;
    public Bowl(int food) {
        if (food < 0) throw new IllegalArgumentException("Количество еды не может быть отрицательным");
        this.food = food;
    }
    public int getFood() { return food; }
    public boolean takeFood(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Количество должно быть положительным");
        if (food < amount) return false;
        food -= amount;
        return true;
    }
    public void addFood(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Количество должно быть положительным");
        food = Math.addExact(food, amount);
    }
}
