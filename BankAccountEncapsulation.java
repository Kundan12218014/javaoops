import java.util.*;

class BankAccount {
  private String accountNumber;
  private double balance;
  private int pin;
  private static final double LIMIT = 10000.0;
  private List<String> history = new ArrayList<>();

  // constructor
  public BankAccount(String AccountNumber, int balance, int pin) {
    this.accountNumber = accountNumber;
    this.balance = balance;
    this.pin = pin;
  }

  public void changePin(Scanner sc) {
    if (!verifyPin(sc))
      return;
    System.out.println("Enter new 4-digit PIN: ");
    int newPin = sc.nextInt();
    if (newPin < 1000 || newPin > 9999) {
      history.add("PIN change failed due to invalid input " + newPin);
      System.out.println("Invalid PIN.Must be 4 digits");
      return;
    }
    this.pin = newPin;
    System.out.println("Pin changed sucessfully.");
    history.add("PIN change sucessfully");
  }

  private boolean verifyPin(Scanner sc) {
    int attempts = 3;
    while (attempts > 0) {
      System.out.print("Enter PIN (0 to Cancel): ");
      int enteredPin = sc.nextInt();
      if (enteredPin == 0) {
        System.out.println("Transaction cancelled.");
        return false;
      }
      if (enteredPin == this.pin) {
        return true;
      }
      attempts--;
      if (attempts > 0) {
        System.out.println("Incorrect PIN. " + attempts + " attemp(s) left.");
      } else {
        System.out.println("Too many failed attempts. Access blocked");
      }
    }
    return false;
  }

  public void viewHistory(Scanner sc) {
    if (!verifyPin(sc))
      return;
    history.add("Viewed Transaction history");
    System.out.println("========== Transaction History ==========");
    if (history.isEmpty()) {
      System.out.println("No transactions yet");
    } else {
      for (String entry : history) {
        System.out.println("- " + entry);
      }
    }
  }

  public void getBalance(Scanner sc) {
    if (!verifyPin(sc))
      return;
    System.out.println("Current Balance is : " + balance);
    history.add("Checked balance: ₹" + balance);
  }

  public void setBalance(int amount) {
    if (amount >= 0) {
      this.balance = amount;
    }
  }

  public void deposit(double amount, Scanner sc) {
    if (!verifyPin(sc))
      return;
    if (amount > 0 && amount <= LIMIT) {
      balance += amount;
      history.add("Deposited rs: " + amount);
      System.out.println("Rs." + amount + " is deposited sucessfully.");
    } else {
      history.add("Failed deposit attempt: " + amount);
      System.out.println("Deposit failed: Exceeds Rs. " + LIMIT + " limit");
    }
  }

  public void withdraw(double amount, Scanner sc) {
    if (!verifyPin(sc))
      return;
    if (amount > 0 && amount <= balance && amount <= LIMIT) {
      balance -= amount;
      history.add("Withdrew rs: " + amount);
      System.out.println("₹" + amount + " withdrawn successfully.");
    } else {
      history.add("Failed withdrawal attemps: rs: " + amount);
      System.out.println("Withdrawal failed: Check balance or limit (Rs." + LIMIT + ").");
    }
  }

  public void displayDetails() {
    System.out.println("Account Number : " + accountNumber);
    System.out.println("Current Balance : ₹ " + balance);
  }

}

public class BankAccountEncapsulation {
  public static void main(String args[]) {
    BankAccount account = new BankAccount("AC12348762", 1000000, 1234);
    Scanner sc = new Scanner(System.in);
    while (true) {
      System.out.println("\n============= ATM MENU ==============");
      System.out.println("1. View Balance");
      System.out.println("2. Deposit");
      System.out.println("3. Withdraw");
      System.out.println("4. Change PIN");
      System.out.println("5. View Transection History");
      System.out.println("6. Exit");
      System.out.println("Choose an option: ");

      int choice = sc.nextInt();

      switch (choice) {
        case 1:
          account.getBalance(sc);
          break;
        case 2:
          System.out.print("Enter amount to deposit: ");
          double dep = sc.nextDouble();
          account.deposit(dep, sc);
          break;
        case 3:
          System.out.print("Enter the amount to withdraw: ");
          double wd = sc.nextDouble();
          account.withdraw(wd, sc);
          break;
        case 4:
          account.changePin(sc);
          break;
        case 6:
          System.out.println("Thank you for using the ATM. Good Bye");
          System.exit(0);
          break;
        case 5:
          account.viewHistory(sc);
          break;
        default:
          System.out.println("Invalid option. Try again. ");
      }
    }
  }
}
