import java.util.Scanner;
public class aja{
   public static void main(String[] var0) {
      Scanner obj=new Scanner(System.in);
      System.out.println("enter the word");
      String word=obj.nextLine();
      System.out.println(word.length());
      String words=obj.nextLine();
      System.out.println((words+words).contains(word));
   }
    
}
