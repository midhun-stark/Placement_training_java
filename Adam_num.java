package placement_training_java;
import java.util.*;
public class Adam_number {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int temp = n;
        int n_pow = n * n;
        int n_rev = 0;
        int pow_rev = 0;
        System.out.println("Power of the given number is: " + n_pow);
        int temp1 = n;
        while (temp1 > 0) {
            int digit = temp1 % 10;
            n_rev = n_rev * 10 + digit;
            temp1 = temp1 / 10;
        }
        System.out.println("Reverse of the given number is: " + n_rev);
        int rev_pow = n_rev * n_rev;

        System.out.println("Power of reversed number is: " + rev_pow);
        int temp2 = n_pow;

        while (temp2 > 0) {
            int digit = temp2 % 10;
            pow_rev = pow_rev * 10 + digit;
            temp2 = temp2 / 10;
        }
        System.out.println("The reverse of the power is: " + pow_rev);

        if (pow_rev == rev_pow) {
            System.out.println(temp + " is an Adam number");
        } else {
            System.out.println(temp + " is not an Adam number");
        }

    }
}
