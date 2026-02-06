import java.util.Scanner;
public class DivideWithoutDivision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter dividend: ");
        int dividend = sc.nextInt();
        System.out.print("Enter divisor: ");
        int divisor = sc.nextInt();
        if (divisor == 0) {
            System.out.println("Division by zero not allowed");
            return;
        }
        boolean isNegative = false;
        if (dividend < 0) {
            dividend = add(~dividend, 1);
            isNegative = !isNegative;
        }
        if (divisor < 0) {
            divisor = add(~divisor, 1);  
            isNegative = !isNegative;
        }
        int quotient = 0;
        while (dividend >= divisor) {
            int temp = divisor;
            int multiple = 1;
            while ((temp << 1) <= dividend) {
                temp <<= 1;
                multiple <<= 1;
            }
            dividend = add(dividend, add(~temp, 1));
            quotient = add(quotient, multiple);
        }
        if (isNegative) {
            quotient = add(~quotient, 1);
        }
        System.out.println("Quotient = " + quotient);
        sc.close();
    }
    static int add(int x, int y) {
        while (y != 0) {
            int carry = x & y;
            x = x ^ y;
            y = carry << 1;
        }
        return x;
    }
}
