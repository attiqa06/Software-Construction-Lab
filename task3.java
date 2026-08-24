//make a for loop to take 5 user inputs and print
import

public class task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter input " + (i + 1) + ": ");
            String input = scanner.nextLine();
            System.out.println("You entered: " + input);
        }
        scanner.close();
    }
}