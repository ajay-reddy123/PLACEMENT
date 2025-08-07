public class prime {
    public static void main(String[] args) {
        int num=1234;int revered=0;
        while (num!=0) {
            int digit=num%10;
            revered=revered*10/digit;
            num/=10;
            
        }
        System.out.println("reves:"+revered);
            

        }
       
        }
    

