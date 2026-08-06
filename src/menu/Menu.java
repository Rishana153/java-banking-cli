package menu;

import Service.BankService;
import model.Account;

import java.util.Scanner;

public class Menu {
    private BankService bankService;

    public Menu(BankService bankService){
        this.bankService=bankService;
    }

    Scanner sc = new Scanner(System.in);

    public void showMenu(){
        while(true) {

            System.out.println("1.create account");
            System.out.println("2.Deposit amount");
            System.out.println("3.Withdraw amount");
            System.out.println("4.Transfer amount");
            System.out.println("5.Check Balance");
            System.out.println("6.Exit");

            System.out.println("Enter your choice");

            int choice = sc.nextInt();
            switch(choice){
                case 1:{
                    System.out.println("enter the account number");
                    int AccountNumber =sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter the account holder name");
                    String holder=sc.nextLine();

                    System.out.println("Enter the password");
                    String password = sc.nextLine();

                    System.out.println("Enter the initiall value");
                    double amount = sc.nextDouble();

                    Account account = new Account(AccountNumber,holder,password,amount);

                    if(bankService.createAccount(account)) {
                        System.out.println("Account created successfully");
                    }else{
                        System.out.println("Account already exist");
                    }
                    break;
                }

                case 2:{
                    System.out.println("Enter the Account number");
                    int accountNumber=sc.nextInt();

                    System.out.println("Enter the amount");
                    double amount = sc.nextDouble();

                    if(bankService.depositMoney(accountNumber,amount)) {
                        System.out.println("Deposit successful.");
                    }else{
                        System.out.println("Account not found");
                    }
                    break;
                }
                case 3:{
                    System.out.println("Enter the account number");
                    int account=sc.nextInt();

                    System.out.println("enter the amount ");
                    double amount=sc.nextDouble();

                    if(bankService.withdrawMoney(account,amount)){
                        System.out.println("Withdrawal successfull");
                    }else{
                        System.out.println("Unsuccessfull");
                    }
                    break;
                }
                case 4:{
                    System.out.println("Enter the sender account number");
                    int sender=sc.nextInt();

                    System.out.println("Enter the account number of receiver");
                    int receiver=sc.nextInt();


                    System.out.println("Enter the  amount to transfer");
                    double amount=sc.nextDouble();

                    bankService.transferAmount(sender,receiver,amount);
                    break;

                }
                case 5:{
                    System.out.println("Enter account number ");
                    int ac=sc.nextInt();

                    bankService.checkBalance(ac);
                    break;
                }
                case 6:{
                    System.out.println("Thank you for using Ebanking service");
                    return;
                }
                default:System.out.println("Invalid choice");
            }
        }
    }
}
