import java.util.Scanner;

public class Largernumber {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        System.out.print("Enter integer a: ") ;
        int a = input.nextInt();

        System.out.print("Enter integer b: ") ;
        int b = input.nextInt();

        System.out.print("Enter integer c: ");
        int c = input.nextInt();

        int largest;
        String largestVar;

        if (a >= b && a <= c) {
            largest = a;
            largestVar = "a"; 
        }else if (b >= a && b >= c) {
            largest = b;
            largestVar = "b";
        }else{
            largest = c;
            largestVar = "c";
        }

        System.out.print("the largest number is " + largestVar + " = " + largest);

        input.close();
    }
}
