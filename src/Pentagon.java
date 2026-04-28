class Pentagon extends Shape {
    private final double side;

    public Pentagon(double side) {
        super("правильний п'ятикутник");
        this.side = side;
    }

    public double getSide() {
        return side;
    }

    @Override
    public double getArea() {
        return 0.25 * Math.sqrt(5 * (5 + 2 * Math.sqrt(5))) * getSide() * getSide();
    }

    @Override
    public double getPerimeter() {
        return 5 * getSide();
    }
}
