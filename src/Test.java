package src;

public class Test {
    public static void main(String[] args) {
        System.out.println("Circle class");
        
        Circle c1 = new Circle();
        System.out.println(c1);
        System.out.println("Area c1: " + c1.getArea());

        Circle c2 = new Circle(3.5, "blue");
        System.out.println(c2);
        System.out.println("Area c2: " + c2.getArea());
        System.out.println("\nCylinder class");

        Cylinder cy1 = new Cylinder();
        System.out.println(cy1);
        System.out.println("Area cy1: " + cy1.getArea());
        System.out.println("Volumn cy1: " + cy1.getVolume());

        Cylinder cy2 = new Cylinder(5.0, 2.0, "green");
        System.out.println(cy2);
        System.out.println("Area cy2: " + cy2.getArea());
        System.out.println("Volumn cy2: " + cy2.getVolume());
        cy2.setHeight(7.0);
        System.out.println("Volumn cy2 (after change height): " + cy2.getVolume());
    }
}
