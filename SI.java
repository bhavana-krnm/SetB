import java.util.Scanner;

public class SI{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter principle:");
        double p=sc.nextDouble();
        System.out.println("Enter rate of interest:");
        double r=sc.nextDouble();
        System.out.println("Enter Time:");
        int t=sc.nextInt();
        double si=(p*t*r)/100;
        double repay=p+si;
        System.out.println("SI = "+si);
        System.out.println("Repayment Amount = "+repay);
    }
}