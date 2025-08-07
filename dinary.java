import java.util.Scanner;
public class dinary {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("enter the number:");
       int num=obj.nextInt();
       String binary="";
       int temp=num;
       while (temp>0) {
        binary=(temp%2)+binary;
        temp=temp/2;

        
       }
        System.out.println("Binary of " + num + " is: " + binary);
        
        }
        
        
    }
    

