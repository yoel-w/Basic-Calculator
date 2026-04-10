import java.util.Scanner;

public class Main {
    static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int num1 = input.nextInt();
        System.out.println("Enter the second number: ");
        int num2 = input.nextInt();

        System.out.println("Possible calculations:");
        System.out.println("(A)dd");
        System.out.println("(S)ubtract");
        System.out.println("(M)ultiply");
        System.out.println("(D)ivide");

        System.out.println("Please select an option: ");
        String option = input.next();

        if (option.equalsIgnoreCase("M")) {
            int sum = num1 * num2;
            System.out.println(num1 + "*" + num2 + "=" + sum);

        //This is a test
        }
    }
}