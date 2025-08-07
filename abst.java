public class abst {
    public static void main(String[] args) {
        int num=16;
        int result=0;
        int time=Math.abs(7);
        int n=num;
        while (time<0) {
            if ((time&1)==1){
                result=result+n;
            }
            n<<=1;
            time>>=1;



            }
            System.out.println(result);
            
        }
    }
