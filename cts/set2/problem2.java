import java.util.Scanner;

public class problem2 {
  public static void main(String[] args) {
    Scanner obj = new Scanner(System.in);
    System.out.println("Enter a Month:");
    int month = obj.nextInt();
    obj.close();

    if (month > 12) {
      System.out.println("Invalid Month");
      return;
    } else if (month >= 3 && month <= 5) {
      System.out.println("Season:Spring");
    } else if (month >= 6 && month <= 8) {
      System.out.println("Season:Summer");
    } else if (month >= 9 && month <= 11) {
      System.out.println("Season:Autumn");
    } else {
      System.out.println("Season:Winter");
    }

  }
}
