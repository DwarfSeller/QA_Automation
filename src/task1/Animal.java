package task1;

public abstract class Animal {
    private static int count;
    protected final String name;
    private final int runLimit, swimLimit;

    protected Animal(String name, int runLimit, int swimLimit) {
        this.name = name;
        this.runLimit = runLimit;
        this.swimLimit = swimLimit;
        count++;
    }
    public static int getCount() { return count; }
    public void run(int distance) {
        if (distance < 0) throw new IllegalArgumentException("Отрицательная дистанция");
        if (distance <= runLimit) System.out.println(name + " пробежал " + distance + " м.");
        else System.out.println(name + " не может пробежать " + distance + " м.");
    }
    public void swim(int distance) {
        if (distance < 0) throw new IllegalArgumentException("Отрицательная дистанция");
        if (swimLimit == 0) System.out.println(name + " не умеет плавать.");
        else if (distance <= swimLimit) System.out.println(name + " проплыл " + distance + " м.");
        else System.out.println(name + " не может проплыть " + distance + " м.");
    }
}
