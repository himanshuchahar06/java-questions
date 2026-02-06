import java.util.Scanner;
class SmartBillingSystem{
    public static void main(String[] args)
    {
        int price,quantity;
        double bill;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter price");
        price=sc.nextInt();
        System.out.println("Enter quantity");
        quantity=sc.nextInt();
        bill=price*quantity;
        if(bill>=5000)
        {
            bill=bill-bill*0.10;
        }
        else
        {
            bill=bill-bill*0.05;
        }
        bill=bill+bill*0.18;
        System.out.println("Total payable amount = "+bill);
        sc.close();
    }
}