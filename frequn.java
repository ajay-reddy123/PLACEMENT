import java.util.Scanner;
public class frequn {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       System.out.print("enter the size:");
       int size=obj.nextInt();// in using array don't use brackets
       int []arr=new int[size];
       for(int i=1;i<arr.length;i++){
            arr[i]=obj.nextInt();
       }
       int max=arr[0];//for using increment the length for tha max value;
       for(int i:arr){
        if(i>max){
            max=i;

        }
       }
      
       int [] ferq=new int[max+1];// for show the duplicates
       for(int j=0;j<arr.length;j++){
         ferq [arr[j]]++;
       }
       System.out.println("duplicates");
       for(int z=0;z<ferq.length;z++){
        if(ferq[z]>1){
            System.out.print(z+" ");

        }

       }

        }


       
}

        