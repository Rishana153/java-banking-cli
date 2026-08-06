package Storage;

import model.Account;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class FileService {

    private static final String FILE_NAME = "accounts.txt";

    public HashMap<Integer,Account> loadAccounts(){
        HashMap<Integer,Account> accounts= new HashMap<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))){
            String line;
            while((line=reader.readLine())!=null){
                String[] data = line.split(",");
                int accountNumber = Integer.parseInt(data[0]);
                String holder=data[1];
                String passwrod=data[2];
                double balance=Double.parseDouble(data[3]);

                Account account = new Account(accountNumber,holder,passwrod,balance);
                accounts.put(accountNumber,account);
            }
        }catch(IOException e){
            e.printStackTrace();
        }
        return accounts;
    }

    public void saveAccounts(HashMap<Integer, Account> accounts){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))){
            for (Map.Entry<Integer, Account> entry : accounts.entrySet()) {
                Account account = entry.getValue();

                String data = account.getAccountNumber()+","+
                              account.getHolderName()+","+
                              account.getPassword()+","+
                              account.getBalance();

                writer.write(data);
                writer.newLine();
            }
        }catch(IOException e){
            e.printStackTrace();
        }
    }
}
