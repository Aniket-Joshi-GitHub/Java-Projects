package service;


import java.math.BigDecimal;
import pojo.Credit;
import repository.AccountRepository;


public class CreditService implements AccountService
{
	AccountRepository aR ;
	
	
	public CreditService(AccountRepository aR)
	{
		this.aR = aR;
	}
	
	

	
	public void createAccount(Credit account) 
	{
		this.aR.createAccount(account);
    }
	
    public Credit retrieveAccount(String id) 
	{
        return (Credit)this.aR.retrieveAccount(id);
    }

    public void updateAccount(Credit account) 
	{
		this.aR.updateAccount(account);
    }

    public void deleteAccount(String id) 
	{
		this.aR.deleteAccount(id);
    }
	
	
	@Override
	public void deposit(String id, BigDecimal amount)
	{
		Credit account = retrieveAccount(id);
		account.setCreditBalance(account.getCreditBalance().add(amount));
		updateAccount(account);
	}
	@Override
	public void withdraw(String id, BigDecimal amount)
	{
		Credit account = retrieveAccount(id);
		account.setCreditBalance(account.getCreditBalance().subtract(amount));
		updateAccount(account);
	}



}
