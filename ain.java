 public class ain  {
    public static void main(String arg[])
    {
        int num = 12345;
        int count = 0; // count the number of digits
        int sum = 0;   // sum of digits
        int rev = 0;
        while(num>0) // num - 0
        {
            count++;// 
            sum += (num%10); // 
            rev = (rev*10) + (num%10); //rev(54321) = (rev*10)(54320) + (1)(num%10) 
            num /= 10; // num(0)
        }
        System.out.println("Count : " + count);
        System.out.println("Sum of digits: " + sum);
        System.out.println("Reverse: " + rev);
    }
 }
