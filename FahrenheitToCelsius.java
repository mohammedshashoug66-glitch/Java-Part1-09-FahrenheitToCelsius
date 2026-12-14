import java.util.Scanner;
public class FahrenheitToCelsius {
    public static double toCelsius(double fahrenheit) {
        return (5.0 / 9.0) * (fahrenheit - 32);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter temperature in Fahrenheit: ");
        System.out.printf("Celsius: %.2f%n", toCelsius(input.nextDouble()));
        input.close();
    }
}
