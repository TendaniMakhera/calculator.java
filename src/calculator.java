import java.util.Scanner;
import java.util.Random;
public class calculator {
    public static void main (String[]args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random ();
        int number1 = random.nextInt(10);
        int number2 = random.nextInt(10);
        System.out.println("choose an operator ( +, *, -, /): ");
        char operator = scanner.next().charAt(0);
        System.out.println("what is" + number1 +   ""  + operator+  "" + number2  +"?");
        double UserAnswer = scanner.nextDouble();
        double correctAnswer =0;

switch (operator){
    case '+':
    correctAnswer = number1 + number2;
    break;
    case '-':
        correctAnswer = number1 - number2;
        break;

}
scanner.close();
    }


}
