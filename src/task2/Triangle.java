package task2;

public class Triangle implements Shape {
    private final double a, b, c;
    private final String fillColor, borderColor;
    public Triangle(double a, double b, double c, String fillColor, String borderColor) {
        if (!Double.isFinite(a) || !Double.isFinite(b) || !Double.isFinite(c) ||
                a <= 0 || b <= 0 || c <= 0 || a + b <= c || a + c <= b || b + c <= a)
            throw new IllegalArgumentException("Такой треугольник не существует");
        this.a = a; this.b = b; this.c = c;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }
    public double area() {
        double p = perimeter() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
    public double[] sides() { return new double[]{a, b, c}; }
    public String getName() { return "Треугольник"; }
    public String getFillColor() { return fillColor; }
    public String getBorderColor() { return borderColor; }
}
