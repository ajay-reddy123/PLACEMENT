import java.util.Scanner;
public class fibo {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("enter the number:");
        int n=10;
        int a=0;
        int b=1;
        System.out.print(a+" ");
        System.out.print(b+" ");
        for(int i=2;i<=n;i++){
           int  c=a+b;
           System.out.print(c+" ");
           a=b;
           b=c;
 
        }


    }
    
}
