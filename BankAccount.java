import java.util.Scanner;
public class BankAccount{
    Scanner sc=new Scanner(System.in);
    private long accountID;
    private double balance;
    public BankAccount(long a,double b){
        this.accountID=a;
        this.balance=b;
    }
    public long getAccountID(){
        return accountID;
    }public double getBalance(){
        return balance;
    }public void setAccountID(long newID ){
        this.accountID=newID;
    }public void setBalance(double newBalance){
        this.balance=newBalance;
    }
    public void deposit(double  amountdepositmoney){
        if (amountdepositmoney<0){
            System.out.println("Invalid money amount please enter valid value");

            }else if(amountdepositmoney>0) {
            balance += amountdepositmoney;
            System.out.println("Your new balance:" + balance);

        }
    }public void withdraw(double amountwithdrawmoney){
        if(amountwithdrawmoney>balance){
            System.out.println("Your balance is not enought!!");
            System.out.println("Do you wanna get into debt?");
            System.out.println("1-Yes or 2-No");
            int answer=sc.nextInt();
            switch (answer){
                case 1:
                    balance=(balance-amountwithdrawmoney);
                    System.out.println("Withdraw is completed.");
                    System.out.println("Your new balance is: " + balance);
                    break;
                case 2:
                    System.out.println("Your operation is cancelled.Have a nice day!");
                    break;
            }
        }else if(amountwithdrawmoney<=balance){
            balance-=amountwithdrawmoney;
            System.out.println("Your operation is successful! ");
            System.out.println("Your withdraw: " + amountwithdrawmoney );
            System.out.println("Your new balance: " + balance);
        }
    }public void accountDetails(){
        System.out.println("-----Account Details-----");
        System.out.println("Your bank ID: " + accountID);
        System.out.println("Your balance: " + balance );
        System.out.println("____________________________");
    }
}
