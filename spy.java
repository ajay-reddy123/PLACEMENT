import java.util.Scanner;
public class spy {
    public static void main(String []arg){
        Scanner obj=new Scanner(System.in);
        int num=66;
        int add=num/9;
        int rom=num%9;
        int sum=0;
        System.out.print(rom);
        for (int i=1; i<=add;i++){
            sum=sum*10+9;
        }
        System.out.print(sum);
        



    }
    
}
