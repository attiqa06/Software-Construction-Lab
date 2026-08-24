//make a for loop to take 30 user inputs and print
import java.util.Scanner;
public class task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] inputs = new String[30];
        for (int i = 0; i < 30; i++) { 
            System.out.print("Enter input " + (i + 1) + ": ");
            inputs[i] = scanner.nextLine();
        }
        System.out.println("You entered:");
        for (String input : inputs) {
            System.out.println(input);
        }
        scanner.close();
    }
}