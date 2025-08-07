public class patterss {
    public static void main(String[] args) {
        int num=6;
        for(int i=1;i<=num;i++){
            for(int j=1,k=num;j<=num;j++,k--){
                if (i==1 || i==k){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println("");
        }

    }
    
}
