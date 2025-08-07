import java.util.Scanner;
public class Main 
{
    public static void main (String[] args) 
    {
        Scanner obj=new Scanner(System.in);
        System.out.println("enter the value:");
        int num = obj.nextInt();

        int factor = 1;
        for (int i=1;i<=num;i++){
             factor=factor*i;

        }
        System.out.println(factor);
        
       
     
    }
    

}
