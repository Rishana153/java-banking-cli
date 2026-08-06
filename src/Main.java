import Service.BankService;
import Storage.FileService;
import menu.Menu;
import model.Account;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        FileService fileService=new FileService();
        BankService bankService=new BankService(fileService);
        Menu menu=new Menu(bankService);
        menu.showMenu();
    }
}