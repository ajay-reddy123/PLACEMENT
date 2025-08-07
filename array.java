import java.util.Scanner;
public class array {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("enter the number");
        int size=obj.nextInt();
        obj.nextLine();
        String []cars=new String[size];
        for(int i=1;i<size;i++){
            System.out.println("enter the "+i+"element");
         cars[i]=obj.nextLine();
            
        }System.out.print("[");
        for(String ajay:cars){
            System.out.print(ajay);
            System.out.print(" ");


        }
        System.out.println("]");

    }
    
}
