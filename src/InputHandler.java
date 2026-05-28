import java.util.Scanner;


public class InputHandler
{
    Scanner scanner = new Scanner(System.in);
    public double[] getTwoNumbers() {
        System.out.println("Enter first number: ");
        double a = scanner.nextDouble();
        System.out.println("Enter second number: ");
        double b = scanner.nextDouble();

        return new double[]{a,b};
    }
    public double getSingleNumber(){
     System.out.println("Enter Number: ");
     return  scanner.nextDouble();
    }
}
