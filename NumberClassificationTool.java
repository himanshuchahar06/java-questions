import java.util.Scanner;
class NumberClassificationTool {
    public static void main(String[] args) {
        int num;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number");
        num = sc.nextInt();
        if (num > 0)
            System.out.println("number is postive");
        else
            System.out.println("number is negtive");
        if (num % 2 == 0)
            System.out.println("number is even");
        else
            System.out.println("number is odd");
        if (num % 5 == 0 && num % 7 == 0)
            System.out.println("number is divisile by both 5 & 7");
        else
            System.out.println("number is divisile not by both 5 & 7");
        sc.close();
    }
}
