abstract class Shape implements Calculable {
    private final String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return String.format("- Поточна фігура: %s\n1. Площа: %.2f\n2. Периметр: %.2f",
                name, getArea(), getPerimeter());
    }
}
