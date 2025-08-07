import java.util.Scanner;
public class ajayreddy {
    public  static double fahrenheitintocelsius(double fahrenheit) {
        double celsius=(fahrenheit-32)*5/9;
        return celsius;

    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter the numnber :");
        double fahrenheit=obj.nextDouble();
        double celsius = fahrenheitintocelsius(fahrenheit); 
        System.out.println(fahrenheit + "°F = " + celsius + "°C");
        

    }
    
        
    }
