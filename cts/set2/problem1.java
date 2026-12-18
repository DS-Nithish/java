
import java.util.Scanner;

public class problem1 {
  public static void main(String[] args) {

    Scanner obj = new Scanner(System.in);

    System.out.println("Enter the no of ticket:");
    int ticket = obj.nextInt();

    System.out.println("Do you want refreshment:");
    char ref = obj.next().charAt(0);

    System.out.println("Do you have coupon code:");
    char coupon = obj.next().charAt(0);

    System.out.println("Enter the circle:");
    char circle = obj.next().charAt(0);

    obj.close();

    if (ticket < 5 || ticket > 40) {
      System.out.println("Minimum of 5 and Maximum of 40 Tickets");
      return;
    }

    double cost = 0;

    if (circle == 'k') {
      cost = ticket * 75;
    } else if (circle == 'q') {
      cost = ticket * 150;
    } else {
      System.out.println("Invalid Input");
      return;
    }

    // Bulk discount
    if (ticket > 20) {
      cost = cost * 0.90;
    }

    // Coupon discount
    if (coupon == 'y') {
      cost = cost * 0.98;
    }

    // Refreshment charges
    if (ref == 'y') {
      cost = cost + (ticket * 50);
    }

    System.out.printf("Ticket cost:%.2f%n", cost);
  }
}
