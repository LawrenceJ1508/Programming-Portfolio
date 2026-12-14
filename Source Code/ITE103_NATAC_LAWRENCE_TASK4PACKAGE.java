
package MyPackage;
 
public class MyClass {
 
    // Conversion factor given in the problem statement (1 inch = 2.4 cm)
    private static final double CM_PER_INCH = 2.4;
 
    // Problem 1: Temperature Converter
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 1.8) + 32;
    }
 
    // Problem 2: Even Number Checker
    public static String isEven(int number) {
        if (number % 2 == 0) {
            return "The number " + number + " is Even";
        } else {
            return "The number " + number + " is Odd";
        }
    }
 
    // Problem 3: Inches to Centimeter Converter (static void, displays the result)
    public static void inchesToCm(double inches) {
        double cm = inches * CM_PER_INCH;
        System.out.println(inches + " inch(es) is equal to " + cm + " cm");
    }
 
    // Problem 4: Area of a Rectangle
    public static double areaOfRectangle(double length, double width) {
        return length * width;
    }
 
    // Problem 5: Recursive sum of a range of numbers (inclusive)
    public static int addRangeOfNumbers(int start, int end) {
        if (start > end) {
            return 0;               // base case
        }
        return start + addRangeOfNumbers(start + 1, end);
    }
}