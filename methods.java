public class methods {
 
    public  int add(int a,int b){
        
        return a+b;
   }
   public float sub(float c,float d ){
    return c-d;

   }
   public int multiple(int e,int f ){
    return e*f;

   }
   public float sub(float c,float d ){
    return c/d;

   }
  public static void main(String[] args) {
    methods obj=new methods();
    int addition=obj.add(2, 5);
    float substraction=obj.sub(2.3f, 3.4f);
    System.out.println("number:"+addition);
    System.out.println("numaric"+substraction);
        
    }
  }

    

