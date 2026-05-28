import java.util.Scanner;
import java.util.InputMismatchException;

public class InputHandler {
    Scanner scanner = new Scanner(System.in);

    public double[] getTwoNumbers() {
        double a = 0, b = 0;

        while (true) {
            try {

                System.out.println("Enter first number: ");
                a = scanner.nextDouble();
                System.out.println("Enter second number: ");
                b = scanner.nextDouble();
                break;
            }catch (InputMismatchException e){
                System.out.println("Invalid input.Please enter numbers only.");
                scanner.nextLine(); //clear buffer
            }
        }

        return  new double[]{a,b};
    }

    public double getSingleNumber(){
        double num = 0;
        while(true){
            try{
                System.out.println("Enter number:");
                num = scanner.nextDouble();
                break;

            }catch (InputMismatchException e ){
                System.out.println("Invalid input, Please enter a valid number.");
                scanner.nextLine();
            }
        }
        return  num;
    }
}

