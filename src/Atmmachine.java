import java.util.Scanner;
class  Atmmachine{
    Scanner scn=new Scanner(System.in);
     static int pin=7245;
   static int amount=10000;
    void language(){
        System.out.println("ENTER THE LANGUAGE");
        String language=scn.next();
     }
    void checkBalance(){
        System.out.println("BALANCE:"+amount);
    }
    void cashDeposit(){
        System.out.println("ENTER THE AMOUNT");
        int deposit=scn.nextInt();
        amount=amount+deposit;
        System.out.println("AMOUTN SUCCESSFULLY CREDITED");
    }
    void cashWithdrawal(){
        System.out.println("ENTER THE AMOUNT");
        int withdrawal=scn.nextInt();
        amount=amount-withdrawal;
        System.out.println("AMOUNT SUCCESSFULLY DEBITED");
    }
    public static void main(String []args){
        Atmmachine obj1=new Atmmachine();
        Scanner sc=new Scanner(System.in);
            Boolean bvalue = true;
            System.out.println("Enter the pin");
            int password = sc.nextInt();
            if (password == pin) {
                while (true) {
                    System.out.println("1.LANGUAGE:/n1.TAMIL/n2.ENGLISH");
                    System.out.println("2.CHECK BALANCE:");
                    System.out.println("3.CASH DEPOSIT:");
                    System.out.println("4.CASH WITHDRAWAL");
                    System.out.println("ENTER THE CHOICE");
                    int choic = sc.nextInt();
                    switch (choic) {
                        case 1:
                            obj1.language();
                            continue;
                        case 2:
                            obj1.checkBalance();
                            break;
                        case 3:
                            obj1.cashDeposit();
                            break;
                        case 4:
                            obj1.cashWithdrawal();
                            break;
                        default:
                            System.out.println("invalid choice");
                    }
                }
            } else {
                System.out.println("wrong password");
            }
        }
    }
