import java.util.Scanner;

public class number {
    public static void main(String[] args) throws Exception{
        Scanner scanner = new Scanner (System.in);
        System.out.print("Enter your number: ");
        Double number = scanner.nextDouble();

        if (number >=5 ) {
            System.out.print("is positive");
        }else if (number <=-5) {
            System.out.print("is negative");
        }else if (number >=0) {
            System.out.print("is zero");
        }
        scanner.close();
    }
}
