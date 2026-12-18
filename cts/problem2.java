import java.util.*;

public class problem2 {
  public static void main(String[] args) {

    int pizza = 100;
    int puffs = 20;
    int cooldrink = 10;
    Scanner scanner = new Scanner(System.in);
    System.out.println("Enter the no of pizzas bought:");
    int pi = scanner.nextInt();
    System.out.println("Enter the no of puffs bought:");
    int pu = scanner.nextInt();
    System.out.println("Enter the no of cool drinks bought:");
    int cu = scanner.nextInt();
    scanner.close();
    int total_price = pizza * pi + puffs * pu + cooldrink * cu;
    System.out.println("No of pizzas:" + pi);
    System.out.println("No of puffs:" + pu);
    System.out.println("No of cooldrinks:" + cu);
    System.out.println("Total price=" + total_price);

    System.out.println("ENJOY THE SHOW!!!");

  }

}
