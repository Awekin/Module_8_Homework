class Circle extends Shape {
    private final double radius;

    public Circle(double radius) {
        super("коло");
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double getArea() {
        return Math.PI * getRadius() * getRadius();
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}
