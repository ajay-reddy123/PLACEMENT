import java.util.Scanner;
public class swap {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("enter the number:");
        int  a=obj.nextInt();
        int b=obj.nextInt();
        System.out.println("before swap"+a+"and"+b);
        a=a^b;
        b=a^b;
        a=b^a;
        System.out.println("after swap"+a+"and"+b);

        
        }
        
    }
