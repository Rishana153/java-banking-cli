import model.Account;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    Account s1=new Account(1234556,"Rishana","231122",2000);
    System.out.print(s1.getBalance());
    s1.withdraw(200);
    s1.checkBalance();
    }
}