class ShapePrinter {
    public void printShape(Shape shape) {
        System.out.println("\n==== Робота з фігурою: " + shape.getName() + " ====");
        System.out.println("┌ Фігура: " + shape.getName());
        System.out.println("├ 1. Площа: " + shape.getArea());
        System.out.println("└ 2. Периметр: " + shape.getPerimeter() + "\n");

        /* Нижче закоментований рядок виведе загальні відомості про фігуру лише одним повідомленням.
         * - Поточна фігура: [shape]
         * 1. Площа: [area]
         * 2. Периметр: [perimeter]
         */
        /* System.out.println(shape); */
    }
}
