import java.util.Scanner;

public class Value {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your value: ");
        Double value = scanner.nextDouble();

        if (value >=80 && value <=100){
            System.out.print("is A");
        }else if (value >=70 && value <=79) {
            System.out.print("is B");
        }else if (value >=60 && value <=69){
            System.out.print("is C");
        }else if (value >=50 && value <=59){
            System.out.print("is D");
        }else if (value >=0 && value <=49){
            System.out.print("is F");
        }
        scanner.close();
    }
}
