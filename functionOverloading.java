class AreaCalculator {


    double area(double side) {
        return side * side;
    }


    double area(double length, double width) {
        return length * width;
    }


    double area(float radius) {
        return 3.14 * radius * radius;
    }

 
}



public class functionOverloading {

       public static void main(String[] args) {
        AreaCalculator obj = new AreaCalculator();

        System.out.println("Area of square: " + obj.area(5));
        System.out.println("Area of rectangle: " + obj.area(4, 6));
        System.out.println("Area of circle: " + obj.area(3.0f));
    }
    
}
