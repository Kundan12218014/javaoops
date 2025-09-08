import java.util.Scanner;
import java.util.*;

class BankAccount{
  private String accountNumber;
  private int balance;
  private int pin;
  private static final double LIMIT=10000.0;
  
  //constructor
  public BankAccount(String AccountNumber,int balance,int pin){
    this.accountNumber=accountNumber;
    this.balance=balance;
    this.pin=pin;
  }
  public void changePin(Scanner sc){
    if(!verifyPin(sc)) return ;
    System.out.println("Enter new 4-digit PIN: ");
    int newPin=sc.nextInt();
    if(newPin<1000||newPin>9999){
      System.out.println("Invalid PIN.Must be 4 digits");
      return;
    }
    this.pin=newPin;
    System.out.println("Pin changed sucessfully.");
  }
  
  private boolean verifyPin(Scanner sc){
    int attempts=3;
    while(attempts>0){
      System.out.println("Enter PIN (0 to Cancel): ");
      int enteredPin=sc.nextInt();
      if(enteredPin==0){
        System.out.println("Transaction cancelled.");
        return false;
      }
      if(enteredPin==this.pin){
        return true;
      }
      attempts--;
      if(attempts>0){
        System.out.println("Incorrect PIN. "+ attempts+" attemp(s) left.");
      }
      else{
        System.out.println("Too many failed attempts. Access blocked");
      }
    }
    return false;
  }
  public void getBalance(Scanner sc){
    if(!verifyPin(sc))return;
    System.out.println("Current Balance is : "+balance);
  }
  public void setBalance(int amount){
    if(amount>=0){
      this.balance=amount;
    }
  }

  public void deposit(int amount,Scanner sc){
      if(!verifyPin(sc)) return;

      
      if(amount>0 && amount<=LIMIT){
        balance+=amount;
        System.out.println("Rs."+amount+" is deposited sucessfully.");
      }
      else{
        System.out.println("Deposit failed: Exceeds Rs. "+LIMIT+" limit");
      }
  }

  public void withdraw(int amount,Scanner sc){
       if(!verifyPin(sc)) return ;
      if(amount>0 && amount<=balance && amount<=LIMIT){
        balance-=amount;
        System.out.println("₹" + amount + " withdrawn successfully.");
      }
      else{
        System.out.println("Withdrawal failed: Check balance or limit (Rs."+LIMIT+").");
      }
  }
  public void displayDetails(){
    System.out.println("Account Number : "+accountNumber);
    System.out.println("Current Balance : ₹ "+balance);
  }

}
public class BankAccountEncapsulation {
  public static void main(String args[]){
    BankAccount account=new BankAccount("AC12348762",1000000,1234);
    Scanner sc =new Scanner(System.in);
    account.displayDetails();
    account.deposit(10000,sc);
    account.withdraw(3000,sc);
    account.getBalance(sc);
    account.changePin(sc);
  }
}
