package model;

public class Account {
    private int accountNumber;
    private String holderName;
    private String password;
    private double balance;

    public Account(int accountNumber , String holderName , String password, double balance){
        this.accountNumber=accountNumber;
        this.holderName=holderName;
        this.password=password;
        this.balance=balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName(){
        return holderName;
    }

    public String getPassword(){
        return password;
    }

    public double getBalance(){
        return balance;
    }

    public void deposit(double amount){
        balance+=amount;
    }

    public void withdraw(double amount){
        if(amount <= balance){
            balance=balance-amount;
        }else{
            System.out.println("InSufficient balance");
        }
    }

    public void checkBalance(){
        System.out.println("your balance is "+balance);
    }
}
