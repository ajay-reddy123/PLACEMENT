import java.util.Scanner; 
public class fe{
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("enter the size");
        int size=obj.nextInt();
        int [] arr=new int[size];
        for(int i=0;i<arr.length;i++){
            arr[i]=obj.nextInt();

        }
        int max=arr[0];
        for(int i:arr){
            if(i>max){
                max=i;
            }
        }
            int[] freq=new int[max+1];
            for (int j=0;j<arr.length;j++){
                 freq[arr[j]]++;
                
            }

            System.out.println("dupilcate");
            for(int z=0;z<freq.length;z++){
                if(freq[z]>1){
                  System.out.print(z+" ");  
                }
            }
            System.out.println();
                System.out.println("uniqe");
                  for(int a=0;a<freq.length;a++){
                if(freq[a]==1){
                  System.out.print(a+" ");  
                }

            }

        

        }
    }
    