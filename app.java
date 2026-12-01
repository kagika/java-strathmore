import java.util.Scanner;

public class app{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Write a value");
        int number = Integer.valueOf(scanner.nextLine());
        System.out.println("You wrote " + number);

    }
}