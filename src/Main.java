import java.util.Scanner;


public  class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();
        InputHandler input = new InputHandler();

        boolean running = true;
        while (running) {
            showMenu();
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    double[] addNums = input.getTwoNumbers();
                    System.out.println("Result: " + calculator.add(addNums[0], addNums[1]));
                    break;

                case 2:
                    double[] subNums = input.getTwoNumbers();
                    System.out.println("Result: " + calculator.subtract(subNums[0], subNums[1]));
                    break;

                case 3:
                    double[] mulNums = input.getTwoNumbers();
                    System.out.println("Result: " + calculator.multiply(mulNums[0], mulNums[1]));
                    break;

                case 4:
                    double [] divNums = input.getTwoNumbers();
                   try {
                       System.out.println("Result: " + calculator.divide(divNums[0], divNums[1]));
                   }catch (ArithmeticException e ){
                       System.out.println("Error: " + e.getMessage());
                   }
                   break;

                case 5:
                    double num = input.getSingleNumber();
                    System.out.println("Square: " +
                            calculator.square(num));
                    break;


                case 6:
                    running = false;
                    System.out.println("Exiting . . . ");
                    break;
                default:
                    System.out.println("Invalid Choice,Enter Input Correctly.");
            }

        }
        scanner.close();
    }
    public static void showMenu() {

        System.out.println("\n======================");
        System.out.println(" CALCULATOR ");
        System.out.println("======================");

        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.println("5. Square");
        System.out.println("6. Exit");

        System.out.print("Enter choice: ");
    }
}

