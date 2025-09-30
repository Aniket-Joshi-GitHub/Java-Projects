package service;

import java.math.BigDecimal;
import pojo.Checking;
import repository.AccountRepository;

public class CheckingService implements AccountService
{
	AccountRepository ar ;
	
	public CheckingService(AccountRepository ar)
	{
		this.ar = ar;
	}
	
	
	
	public void createAccount(Checking account) 
	{
		this.ar.createAccount(account);
    }
	
    public Checking retrieveAccount(String id) 
	{
        return (Checking)this.ar.retrieveAccount(id);
    }

    public void updateAccount(Checking account) 
	{
		this.ar.updateAccount(account);
    }

    public void deleteAccount(String id) 
	{
		this.ar.deleteAccount(id);
    }
	
	
	@Override
	public void deposit(String id, BigDecimal amount)
	{
		Checking account = retrieveAccount(id);
		account.setCheckingBalance(account.getCheckingBalance().add(amount));
		updateAccount(account);
	}
	@Override
	public void withdraw(String id, BigDecimal amount)
	{
		Checking account =  retrieveAccount(id);
		account.setCheckingBalance(account.getCheckingBalance().subtract(amount));
		updateAccount(account);
	}

}
