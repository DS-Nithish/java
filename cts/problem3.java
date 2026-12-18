import java.util.Scanner;

public class problem3 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    // Array to store the 4 inputs
    int[] numbers = new int[4];

    System.out.println("Enter the digits:");

    // 1. Loop 4 times to collect inputs
    for (int i = 0; i < 4; i++) {
      numbers[i] = scanner.nextInt();
    }

    // 2. Loop through the array, convert to char, and print the output
    for (int i = 0; i < 4; i++) {
      int num = numbers[i];
      // Explicitly cast the integer to a char to find its ASCII character
      char character = (char) num;

      System.out.println(num + "-" + character);
    }

    scanner.close();
  }
}
