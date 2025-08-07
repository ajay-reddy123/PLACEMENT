import java.util.Scanner;
public class al {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("enter the alphabets");
        int size =obj.nextInt();
        char []arr=new char[size];
        for(int i=0;i<size;i++){
            arr[i]=obj.next().toLowerCase().charAt(0);
        }
        int []freq=new int[256];
        for(int i=0;i<arr.length;i++){
            freq[arr[i]]++;
        }
        System.out.println("dupicate:");
        for(int i=0;i<freq.length;i++){
            if(freq[i]>1){
                System.out.print((char)+i+" ");
            }
        }
        System.out.println();
        System.out.println("unqie");
        for(int a=0;a<freq.length;a++){
            if(freq[a]==1){
                System.out.print((char)+a+" ");
            }


    }
}
    }
