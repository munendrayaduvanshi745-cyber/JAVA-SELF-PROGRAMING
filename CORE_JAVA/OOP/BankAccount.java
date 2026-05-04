package OOP;
 class Account {
    private String Accountholdername;
    private long MobNo; 
    private double Accountbalance;

     public Account(String Accountholdername , long MobNo , double intialdeposit){
        this.Accountholdername = Accountholdername;
        this.MobNo =MobNo;
        if(intialdeposit < 0){
            System.out.println("intialdeposit can not be zero");
            this.Accountbalance= 0;

        }
        else{
            this.Accountbalance=intialdeposit;

        }

    }


    public long getMobNo(){
        return MobNo;

    }
    public void setMobNo(int MobNo){
        if(String.valueOf(MobNo).length() == 10){
            this.MobNo =MobNo;
            System.out.println("holder contactnumber:"+MobNo);
        }
        
    }

    public double getAccountbalance(){
        return Accountbalance;
    }

    public void setAccountbalance(double Accountbalance){
        if(Accountbalance >=0){
            this.Accountbalance = Accountbalance;
        }
        else{
            System.out.println("balance cannot be zero");
        }
    }

    public void deposit(double amount){
        if(amount >0){
         Accountbalance = Accountbalance + amount;
        System.out.println("deposit successfully:"+amount);
        }
        else{
            System.out.println("deposit amount must be greater than zero");
        }
        
    }


    public void withdraw(double amount){
        if(amount < 0){
             System.out.println("withdraw amount can not be negative");
        }
        else if(amount > Accountbalance){
            System.out.println("withdraw  can not be greater than accountbalance");
        }
        else{
            Accountbalance-= amount;
            System.out.println("withdraw succesfully:"+amount);

        }

    }
    public void availablebalance(){
        System.out.println("available balance"+Accountbalance);
    }
}


public class BankAccount {
    public static void main(String[] args) {
        Account obj = new Account("Munendra yaduvanshi",12345689,50000);

        obj.availablebalance();
        obj.deposit(10000);
        obj.withdraw(1000);
        obj.availablebalance();
        obj.setAccountbalance(40000);
        obj.availablebalance();
        obj.deposit(540000);
        obj.availablebalance();
        

    }
    
}
