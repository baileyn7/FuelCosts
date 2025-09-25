//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        double gasTank = 0.0;
        double MPG = 0.0;
        double gasPrice = 0.0;
        boolean done = false;

        java.util.Scanner scanner = new java.util.Scanner(System.in);

        do {
            System.out.println("Please enter the number of gallons in the tank: ");
            if (scanner.hasNextDouble()) {
                gasTank = scanner.nextDouble();
            }
            System.out.println("Please enter the miles per gallon: ");
            if (scanner.hasNextDouble()) {
                MPG = scanner.nextDouble();
            }
            System.out.println("Please enter the price of a gallon of gas: ");
            if (scanner.hasNextDouble()) {
                gasPrice = scanner.nextDouble();
                done = true;
           }else{
                 System.out.println("Input not valid. Please enter valid inputs.");
                 scanner.nextLine();
            }
        }while (!done);
        double cost = gasPrice * 100;
        double fullTank = gasTank * MPG;
        System.out.println("The cost to drive 100 miles is: " + cost);
        System.out.println("You can drive " + fullTank + " miles on a full tank");
    }
}