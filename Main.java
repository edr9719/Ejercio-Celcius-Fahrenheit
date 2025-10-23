import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Temperature Converter ===");
        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.print("Choose an option (1 or 2): ");
        
        int choice = scanner.nextInt();
        
        switch (choice) {
            case 1:
                convertCelsiusToFahrenheit(scanner);
                break;
            case 2:
                convertFahrenheitToCelsius(scanner);
                break;
            default:
                System.out.println("Invalid choice! Please select 1 or 2.");
        }
        
        scanner.close();
    }
    
    /**
     * Converts Celsius to Fahrenheit
     * Formula: F = (C × 9/5) + 32
     */
    public static void convertCelsiusToFahrenheit(Scanner scanner) {
        System.out.print("Enter temperature in Celsius: ");
        double celsius = scanner.nextDouble();
        
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;
        
        System.out.printf("%.2f°C = %.2f°F%n", celsius, fahrenheit);
    }
    
    /**
     * Converts Fahrenheit to Celsius
     * Formula: C = (F - 32) × 5/9
     */
    public static void convertFahrenheitToCelsius(Scanner scanner) {
        System.out.print("Enter temperature in Fahrenheit: ");
        double fahrenheit = scanner.nextDouble();
        
        double celsius = (fahrenheit - 32) * 5.0 / 9.0;
        
        System.out.printf("%.2f°F = %.2f°C%n", fahrenheit, celsius);
    }
}
