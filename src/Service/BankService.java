package Service;

import Storage.FileService;
import model.Account;

import java.util.HashMap;

public class BankService {

   private HashMap<Integer, Account> accounts = new HashMap<>();
   private FileService fileService;

   public BankService(FileService fileService){
       this.fileService=fileService;
       this.accounts=fileService.loadAccounts();
   }

    public boolean createAccount(Account account){
        if(accounts.containsKey(account.getAccountNumber())){
            return false;
        }
            accounts.put(account.getAccountNumber(), account);
        fileService.saveAccounts(accounts);
            return true;

    }

    public Account findAccount(int accountNumber){
        return accounts.get(accountNumber);
    }

    public boolean depositMoney(int accountNumber, double amount) {

        Account account = accounts.get(accountNumber);

        if(amount <=0){
            return false;
        }
        if (account == null) {
            return false;
        }

        account.deposit(amount);
        fileService.saveAccounts(accounts);
        return true;
    }

    public boolean withdrawMoney(int accountNumber , double amount){
        Account account = accounts.get(accountNumber);
        if(amount<=0) return false;
        if(account == null) {
            return false;
        }
        if(account.withdraw(amount)){
            fileService.saveAccounts(accounts);
            return true;
        }
        return false;

    }

    public boolean transferAmount(int fromAccount , int toAccount ,double amount) {


        if (fromAccount == toAccount ) {
            return false;
        }

        Account sender = accounts.get(fromAccount);
        Account receiver = accounts.get(toAccount);

        if (amount <= 0 || sender == null || receiver == null) {
            return false;
        }

        if(sender.withdraw(amount)){
            receiver.deposit(amount);
            fileService.saveAccounts(accounts);
            return true;
        }

        return false;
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
