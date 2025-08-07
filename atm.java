import java.util.Scanner;
public class atm {
    public static void lines() {
        System.out.println("================================================");
        
    }
    public static void liness() {
        System.out.println("***********************************************");
        
    }
    public static void linesss() {
        System.out.println("!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        
    }
    public static void linessss() {
        System.out.println("$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
        
    }
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        lines();
        System.out.println("WELCOME TO SBI");
          int pin=obj.nextInt();
          float Account_blance=5000f;
        int pin_number=12345;
        for (int i=1;i>0;--i){
                    System.out.println(pin);

           if (pin==pin_number) {
            System.out.println("welcome user");
            System.out.println("1. Credit\n2. Debit\n3. Check Balance\n4. Change PIN Number");
            liness();;
            int choice=obj.nextInt();
            switch (choice) {
                
                case 1:
                System.out.println("Enter the amount to be credited");
                linesss();
                float amount=obj.nextFloat();
                Account_blance=amount+Account_blance;
                System.out.println("Amount credited. Current Balance: " + Account_blance);
                break;
                case 2:
                linessss();
                 System.out.println("Enter the amount to be debit");
                float debitamount=obj.nextFloat();
                if(debitamount<=Account_blance){
                Account_blance=Account_blance-debitamount;
                System.out.println("Amount debited. Current Balance: "+Account_blance);
                lines();
                }else{
                    System.out.println("Insufficient balance");
                }
                case 3:
                        System.out.println("Your current balance is:" + Account_blance);
                        break;

                    case 4:
                    lines();
                        System.out.print("Enter your new PIN: ");
                        pin_number = obj.nextInt();
                        System.out.println("PIN changed successfully.");
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            } else {
                System.out.println("Incorrect PIN. Try again.");
            }
            }
           
           }

        }
