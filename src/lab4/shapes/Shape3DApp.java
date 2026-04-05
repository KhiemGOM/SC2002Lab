package lab4.shapes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Shape3DApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Shape> shapes = new ArrayList<>();

        System.out.print("Enter total number of 3D shapes: ");
        int totalShapes = sc.nextInt();

        for (int i = 0; i < totalShapes; i++) {
            System.out.println("Choose 3D shape: 1-Sphere 2-SquarePyramid 3-Cuboid 4-Cone 5-Cylinder");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("radius: ");
                    shapes.add(new Sphere(sc.nextDouble()));
                    break;
                case 2:
                    System.out.print("base side: ");
                    double side = sc.nextDouble();
                    System.out.print("height: ");
                    double h = sc.nextDouble();
                    shapes.add(new SquarePyramid(side, h));
                    break;
                case 3:
                    System.out.print("length: ");
                    double l = sc.nextDouble();
                    System.out.print("breadth: ");
                    double b = sc.nextDouble();
                    System.out.print("height: ");
                    double cuboidH = sc.nextDouble();
                    shapes.add(new Cuboid(l, b, cuboidH));
                    break;
                case 4:
                    System.out.print("radius: ");
                    double coneR = sc.nextDouble();
                    System.out.print("height: ");
                    double coneH = sc.nextDouble();
                    shapes.add(new Cone(coneR, coneH));
                    break;
                case 5:
                    System.out.print("radius: ");
                    double cylR = sc.nextDouble();
                    System.out.print("height: ");
                    double cylH = sc.nextDouble();
                    shapes.add(new Cylinder(cylR, cylH));
                    break;
                default:
                    System.out.println("Invalid shape selection. Try again.");
                    i--;
            }
        }

        System.out.println("Choose calculation type: 1-Surface Area");
        int calcType = sc.nextInt();
        if (calcType != 1) {
            System.out.println("Unsupported calculation type.");
            return;
        }

        double totalArea = 0.0;
        for (Shape s : shapes) {
            totalArea += s.calculateArea();
        }
        System.out.printf("Total 3D surface area = %.6f%n", totalArea);
    }
}
