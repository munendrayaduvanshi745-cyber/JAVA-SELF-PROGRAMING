package OOP;
class BankAccount {
    private String AccountHolderName;
    private long AccountNumber;
    private double AccountBalance;
    private long MobNo;

    public BankAccount(String AccountHolderName, long AccountNumber, double AccountBalance, long MobNo){
        this.AccountHolderName = AccountHolderName;
        this.AccountNumber = AccountNumber;
        this.MobNo = MobNo;
        setAccountBalance(AccountBalance);
    }

    public String getAccountHolderName(){
        return AccountHolderName;
    }

    public void setAccountHolderName(String name){
        this.AccountHolderName = name;
    }

    public long getAccountNumber(){
        return AccountNumber;
    }

    public double getAccountBalance(){
        return AccountBalance;
    }

    public void setAccountBalance(double balance){
        if (balance >= 0) {
            this.AccountBalance = balance;
        } else {
            System.out.println("Balance must be positive");
            this.AccountBalance = 0;
        }
    }

    public void setMobNo(long MobNo){
        if(String.valueOf(MobNo).length() == 10){
            this.MobNo = MobNo;
        } else {
            System.out.println("Not valid number");
        }
    }

    public long getMobNo(){
        return MobNo;
    }

    public void deposit(double amount){
        if (amount > 0) {
            setAccountBalance(AccountBalance + amount);
        } else {
            System.out.println("Invalid amount");
        }
    }

    public void withdrawl(double amount){
        if (amount <= 0) {
            System.out.println("Invalid amount");    
        } else if(amount > AccountBalance){
            System.out.println("Insufficient fund");
        } else {
            setAccountBalance(AccountBalance - amount);
        }
    }

    public void showDetails(){
        System.out.println("Name: " + AccountHolderName);
        System.out.println("Account number: " + AccountNumber);
        System.out.println("Balance: " + AccountBalance);
    }
}

class SavingAccount extends BankAccount {
    private float interestRate;

    public SavingAccount(String AccountHolderName, long AccountNumber, double AccountBalance, float interestRate, long MobNo){
        super(AccountHolderName, AccountNumber, AccountBalance, MobNo);
        this.interestRate = interestRate;
    }

    public void addInterest(){
        double interest = getAccountBalance() * interestRate / 100;
        setAccountBalance(getAccountBalance() + interest);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        SavingAccount account1 = new SavingAccount("Munendra", 750041239730480L, 50000, 10, 9528909282L);
        account1.deposit(1900);
        account1.withdrawl(23000);
        account1.addInterest();
        account1.showDetails();
    }
}