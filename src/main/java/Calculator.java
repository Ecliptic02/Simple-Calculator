import java.util.Arrays;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args){
        //Defining two variables to use to take user input
        double numb1;
        double numb2;

        //ask for user input of the two numbers
        System.out.println("Enter two numbers: ");
        Scanner scanner = new Scanner(System.in);

        //taking the inputs and storing them inside the two variables
        numb1 = scanner.nextInt();
        numb2 = scanner.nextInt();

        //Statement to correct the user if they

        //Ask the user to choose an operator + - * /
        String[] operators = {"Addition -> +","Subtraction -> -","Multiplication -> *","Division -> /","Doubling the Sum -> 2"};
        System.out.println("Please enter one of the following operator symbols to calculate:");

        //Printing the options in a bullet point list to make it look bonita (*^∇^*)
        for (String operator : operators){
            System.out.println("\u2022 " + operator);
        }
        //Creating a variable to store the final result
        double result = 0;

        //Choosing Method depending on user input
        while(true){
             char option = scanner.next().charAt(0);
             switch(option){
                 //Case to add two numbers
                 case '+':
                     result = add(numb1,numb2);
                     break;
                //Case to minus two numbers
                 case '-':
                     result = subtract(numb1,numb2);
                     break;
                 //Case for the product of two numbers
                 case '*':
                     result = product(numb1,numb2);
                     break;
                 //Case to divide two numbers
                 case '/':
                     if (numb1 ==0 | numb2 == 0) {
                         System.out.println("You can't divide with zero silly");
                         break;
                     }
                     else if (numb1 != 0 | numb2 != 0) {
                         result = divide(numb1, numb2);
                         break;
                     }
                 //Case for adding then doubling two numbers
                 case '2':
                     result = addDouble(numb1,numb2);
                     break;
             }
            //print the final result
            System.out.println("The result is: " + result);
            System.out.println("Thank you (^o^)");
            System.exit(0);
        }

    }
    //Method for addition
    public static double add(double number1, double number2){
        return (double) number1 + number2;
    }
    //Method for subtraction
    public static double subtract(double number1, double number2){
        return (double) number1 - number2;
    }
    //Method to find the product
    public static double product(double number1, double number2){
        return (double) number1 * number2;
    }
    //Method for division
    public static double divide(double number1, double number2){
        return (double) number1 / number2;
    }
    //Method for addition then doubling
    public static double addDouble(double number1, double number2) {
        double addtemp = add(number1,number2);
        return (double) addtemp * 2;
    }
}
