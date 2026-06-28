public class area {
    public static void main(String[] args) {
        int length = 10, width = 20, height = 30;
        System.out.println("Area of rectangle: " + (length * width));

        double radius = 5.0;
        System.out.println("Area of circle: " + (3.14 * radius * radius));

        System.out.println("volume of sphere: " + (4.0 / 3.0 * 3.14 * radius * radius * radius));

        System.out.println("volume of cylinder: " + (3.14 * radius * radius * length));

        System.out.println("volume of cone: " + (1.0 / 3.0 * 3.14 * radius * radius * length));

        System.out.println("volume of cube: " + (length * length * length));

        System.out.println("volume of cuboid: " + (length * width * height));

        
    }
}
