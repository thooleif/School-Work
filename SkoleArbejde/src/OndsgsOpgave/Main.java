package OndsgsOpgave;

import java.util.ArrayList;

public class Main {
    void main() {

        ArrayList<Shape> shapes = new ArrayList<>();
        shapes.add(new Rectangle(7, 9));
        shapes.add(new Circle(8));
        shapes.add(new Triangle(10, 12, 15));

        double totalArea = 0;
        double totalPerimeter = 0;

        for(Shape s : shapes){
            totalArea += s.getArea();
        }

        for(Shape s : shapes){
            totalPerimeter = s.getPerimeter();
        }

        System.out.println("Total area: " + totalArea);
        System.out.println("Total perimeter: " + totalPerimeter);
    }
}
