import java.util.Scanner;

public class Discount {
    public static void main(String[] args) throws Exception{
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter total spent: ");
        Double totalSpent = scanner.nextDouble();
        Double totalpay = totalSpent;
        double Discount = 0.00;
        if (totalSpent >= 2000000) {
            //get 20% discount if total spent is greater then 1000000
            Discount = 20/100 * totalSpent;
        }else if (totalSpent >= 1000000) { 
            //get 10% discount if total spent is greater then 1000000
            Discount = 10/100 * totalSpent;
        }
        totalpay = totalSpent - Discount;
        System.out.println("total payment: " + totalpay);
        scanner.close();
    }
}
