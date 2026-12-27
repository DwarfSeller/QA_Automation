package task2;

public interface Shape {
    double area();
    double[] sides();
    String getName();
    String getFillColor();
    String getBorderColor();
    default double perimeter() {
        double result = 0;
        for (double side : sides()) result += side;
        return result;
    }
    default void printInfo() {
        System.out.printf(java.util.Locale.US,
                "%s: периметр = %.2f; площадь = %.2f; цвет фона = %s; цвет границ = %s%n",
                getName(), perimeter(), area(), getFillColor(), getBorderColor());
    }
}
