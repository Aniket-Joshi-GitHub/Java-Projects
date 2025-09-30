package presentation;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import static constants.AccountType.*;
import static constants.Transaction.*;
import pojo.Checking;
import pojo.Credit;
import repository.AccountRepository;
import service.AccountService;
import service.CheckingService;
import service.CreditService;


public class Main 
{

    static Path[] paths = new Path[] {Paths.get("data/accounts.txt"), Paths.get("data/transactions.txt")};
    static AccountRepository accountRepository = new AccountRepository();
    static CheckingService checkingService = new CheckingService(accountRepository);
    static CreditService creditService = new CreditService(accountRepository);

    public static void main(String[] args) 
    {
        try {
            loadAccounts();
            applyTransactions();
            finalTest();
        } catch (IOException exception) 
        {
            System.out.println(exception.getMessage());
        }
    }

    public static void loadAccounts() throws IOException 
    {
        Files.lines(paths[0])
            .forEach(line -> {
                String[] words = line.split(" ");
                if (words[0].equals(CHECKING.toString())) 
                {
                    checkingService.createAccount(new Checking(words[1], new BigDecimal(words[2])));
                } else 
                {
                    creditService.createAccount(new Credit(words[1], new BigDecimal(words[2])));
                }
            });
    }

    public static void applyTransactions() throws IOException 
    {
        Files.lines(paths[1])
            .forEach(line -> {
                String[] words = line.split(" ");
                Boolean isChecking = words[0].equals(CHECKING.toString());
                AccountService accountService = isChecking ? checkingService : creditService;
                if (words[2].equals(DEPOSIT.toString())) 
                {
                    accountService.deposit(words[1], new BigDecimal(words[3]));
                } else 
                {
                    accountService.withdraw(words[1], new BigDecimal(words[3]));
                }
        });
    }

    public static void finalTest() throws IOException 
    {
        System.out.println("Account A1234B Balance: " + checkingService.retrieveAccount("A1234B").getCheckingBalance());
        System.out.println("Account E3456F Balance: " + checkingService.retrieveAccount("E3456F").getCheckingBalance());
        System.out.println("Account I5678J Balance: " + checkingService.retrieveAccount("I5678J").getCheckingBalance());
        System.out.println("Account C2345D Credit: " + creditService.retrieveAccount("C2345D").getCreditBalance());
        System.out.println("Account G4567H Credit: " + creditService.retrieveAccount("G4567H").getCreditBalance());
    }

}



/*

Output : 

C:\Users\anijoshi\Desktop\starter-project>javac Main.java

C:\Users\anijoshi\Desktop\starter-project>java Main
Account A1234B Balance: 516.00
Account E3456F Balance: 335.43
Account I5678J Balance: 135.18
Account C2345D Credit: -20.36
Account G4567H Credit: 234.93

*/
