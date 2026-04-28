public class Main {
    static void main() {
        Shape circle = new Circle(20);                  // (radius)
        Shape quad = new Quad(20, 10);           // (width, height)
        Shape triangle = new Triangle(10, 15, 10);   // (a, b, c)
        Shape pentagon = new Pentagon(10);               // (side)
        Shape square = new Square(5);                    // (side)

        ShapePrinter printer = new ShapePrinter();

        printer.printShape(circle);
        printer.printShape(quad);
        printer.printShape(triangle);
        printer.printShape(pentagon);
        printer.printShape(square);
    }
}