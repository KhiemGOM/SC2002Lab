package lab4.shapes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Shape2DApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Shape> shapes = new ArrayList<>();

        System.out.print("Enter total number of 2D shapes: ");
        int totalShapes = sc.nextInt();

        for (int i = 0; i < totalShapes; i++) {
            System.out.println("Choose 2D shape: 1-Square 2-Rectangle 3-Circle 4-Triangle");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("side: ");
                    shapes.add(new Square(sc.nextDouble()));
                    break;
                case 2:
                    System.out.print("length: ");
                    double l = sc.nextDouble();
                    System.out.print("breadth: ");
                    double b = sc.nextDouble();
                    shapes.add(new Rectangle(l, b));
                    break;
                case 3:
                    System.out.print("radius: ");
                    shapes.add(new Circle(sc.nextDouble()));
                    break;
                case 4:
                    System.out.print("base: ");
                    double base = sc.nextDouble();
                    System.out.print("height: ");
                    double height = sc.nextDouble();
                    shapes.add(new Triangle(base, height));
                    break;
                default:
                    System.out.println("Invalid shape selection. Try again.");
                    i--;
            }
        }

        System.out.println("Choose calculation type: 1-Area");
        int calcType = sc.nextInt();
        if (calcType != 1) {
            System.out.println("Unsupported calculation type.");
            return;
        }

        double totalArea = 0.0;
        for (Shape s : shapes) {
            totalArea += s.calculateArea();
        }
        System.out.printf("Total 2D area = %.6f%n", totalArea);
    }
}
