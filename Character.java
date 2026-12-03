import java.util.Scanner;

public class Character {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Character:");
        char c=sc.nextLine().charAt(0);
        if(c>='A'&&c<='Z'){
            System.out.println(c+" is a UpperCase Letter");
        }
        else if(c>='a'&&c<='z'){
            System.out.println(c+" is a lowercase letter");
        }
        else if(c>=0&&c<=9){
            System.out.println(c+" is a digit");
        }
        else{
            System.out.println(c+" is a Special Character");
        }
    }
}
