import java.util.Scanner;

public class conditional {
    public static void main(String [] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Input a number from 0 to 100");
        int value = Integer.valueOf(scan.nextLine());
        if (value%5 == 0 && value%3 == 0){
            System.out.println("FizzBuzz");

        }
        else if (value%3 == 0 ){
            System.out.println("Fizz");
        }
        else if(value%5 == 0){
            System.out.println("Buzz");

        }
        
    }

}
