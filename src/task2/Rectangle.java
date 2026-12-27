package task2;

public class Rectangle implements Shape {
    private final double width, height;
    private final String fillColor, borderColor;
    public Rectangle(double width, double height, String fillColor, String borderColor) {
        if (!Double.isFinite(width) || !Double.isFinite(height) || width <= 0 || height <= 0)
            throw new IllegalArgumentException("Некорректные размеры");
        this.width = width;
        this.height = height;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }
    public double area() { return width * height; }
    public double[] sides() { return new double[]{width, height, width, height}; }
    public String getName() { return "Прямоугольник"; }
    public String getFillColor() { return fillColor; }
    public String getBorderColor() { return borderColor; }
}
