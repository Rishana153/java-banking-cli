package Service;

import model.Account;

import java.util.HashMap;

public class BankService {

    HashMap<Integer, Account> accounts = new HashMap<>();

    public boolean createAccount(Account account){
        if(accounts.containsKey(account.getAccountNumber())){
            return false;
        }
            accounts.put(account.getAccountNumber(), account);
            return true;

    }

    public Account findAccount(int accountNumber){
        return accounts.get(accountNumber);
    }

    public void depositMoney(int accountNumber, double amount) {

        Account account = accounts.get(accountNumber);

        if (account != null) {
            account.deposit(amount);
        } else {
            System.out.println("Account not found");
        }
    }

    public void withdrawMoney(int accountNumber , double amount){
        Account account = accounts.get(accountNumber);
        if(account != null){
            account.withdraw(amount);
        }else{
            System.out.println("Account not found");
        }
    }

    public void transferAmount(int fromAccount , int toAccount ,double amount) {


        if (fromAccount == toAccount) {
            System.out.println("cannot transfer to the same account");
            return;
        }

        Account sender = accounts.get(fromAccount);
        Account reciever = accounts.get(toAccount);

        if (amount <= 0) {
            System.out.println("Invalid ammount");
            return;
        }

        if (sender == null) {
            System.out.println("Sender not found");
        }

        if (reciever == null) {
            System.out.println("receiver not found");
        }

        if(sender.withdraw(amount)){
            reciever.deposit(amount);
            System.out.println("amount transfered successfully");
        }
    }

    public void checkBalance(int accountNumber){
        Account ac=accounts.get(accountNumber);
        if(ac != null){
            ac.checkBalance();
        }else{
            System.out.println("Account not found");
        }
    }

}
