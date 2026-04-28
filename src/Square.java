class Square extends Shape {
    private final double side;

    public Square(double side) {
        super("квадрат");
        this.side = side;
    }

    public double getSide() {
        return side;
    }

    @Override
    public double getArea() {
        return getSide() * getSide();
    }

    @Override
    public double getPerimeter() {
        return 4 * getSide();
    }
}
