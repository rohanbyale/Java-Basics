public class CircleCalculator {


    public static double calculateCircumference(double radius) {
        return 2 * Math.PI * radius;
    }

    
    public static void main(String[] args) {
        double radius = 5.0;
        double circumference = calculateCircumference(radius);

        System.out.printf("The circumference of the circle with radius %.2f is %.2f%n", radius, circumference);
    }
}
