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
  public double getBalance(){
    return balance;
  }
  public void setBalance(int amount){
    if(amount>=0){
      this.balance=amount;
    }
  }

  public void deposit(int amount,int enteredPin){
      if(this.pin!=enteredPin){
        System.out.println("Incorrect PIN.");
        return ;
      }
      if(amount>0 && amount<=LIMIT){
        balance+=amount;
        System.out.println("Rs."+amount+" is deposited sucessfully.");
      }
      else{
        System.out.println("Deposit failed: Exceeds Rs. "+LIMIT+" limit");
      }
  }

  public void withdraw(int amount,int enteredPin){
       if (this.pin != enteredPin) {
        System.out.println("Incorrect PIN.");
        return;
    }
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
    account.displayDetails();
    account.deposit(10000,1234);
    account.withdraw(3000,1232);
    System.out.println("Final Balance is ₹ "+account.getBalance());
  }
}
