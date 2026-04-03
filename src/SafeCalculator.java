import java.util.Scanner;
public class SafeCalculator {
    public static void main() {
    Scanner in=new Scanner(System.in);
    while(true){
        System.out.print("Enter first number (or 'exit')=");
        String num1=in.nextLine();
        if(num1.equalsIgnoreCase("exit")){
            System.out.println("Good bye!");
            break;
        }
        System.out.print("Enter second number: ");
        String num2=in.nextLine();
        int number1=Integer.parseInt(num1);
        int number2=Integer.parseInt(num2);
        try {
            int result = number1 / number2;
            System.out.println("Result: " + number1 + "/" + number2 + "=" + result);
        }
        catch(ArithmeticException q){
            System.out.println("Error: cant divide by zero. try again loser");
        }
        catch(NumberFormatException w){
            System.out.println("Please enter valid integer!");
        }



    }
    }
}
