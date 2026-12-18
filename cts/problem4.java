import java.util.Scanner;

public class problem4 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter the no of students placed in CSE:");
    int cse = scanner.nextInt();
    System.out.println("Enter the no of students placed in ECE:");
    int ese = scanner.nextInt();
    System.out.println("Enter the no of students placed in MECH:");
    int mech = scanner.nextInt();

    scanner.close();

    if (cse < 0 || ese < 0 || mech < 0) {
      System.out.println("Input is Invalid");
    } else if (cse > ese && cse > mech) {
      System.out.println("Highest Placement \n CSE");

    } else if (ese > cse && ese > mech) {
      System.out.println("Highest Placement \n ECE");
    } else if (mech > cse && mech > ese) {
      System.out.println("Highest Placement \n MECH");
    } else {
      System.out.println("None of the department has got the highest placement");
    }

  }
}
