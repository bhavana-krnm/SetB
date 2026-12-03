import java.util.Scanner;

public class Multiplication {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Ente Number:");
        int a=sc.nextInt();
        for(int i=1;i<=10;i++){
            int b=a*i;
            System.out.println(a+" *  "+i+" = "+b);
        }
    }
}
