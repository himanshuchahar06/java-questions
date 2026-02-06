import java.util.Scanner;
public class MultiplyWithoutMultiply {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        boolean isNegative = false;
        if (a < 0) {
            a = add(~a, 1); 
            isNegative = !isNegative;
        }
        if (b < 0) {
            b = add(~b, 1); 
            isNegative = !isNegative;
        }
        int result = 0;
        while (b != 0) {
            if ((b & 1) == 1) {
                result = add(result, a);
            }
            a <<= 1;  
            b >>= 1;   
        }
        if (isNegative) {
            result = add(~result, 1);
        }
        System.out.println("Result = " + result);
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
