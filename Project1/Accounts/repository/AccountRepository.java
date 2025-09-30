package repository;


import java.util.HashMap;
import java.util.Map;
import pojo.Account;

public class AccountRepository 
{
	
	
    private Map<String, Account> d = new HashMap<>();



    // CRUD

	
    public void createAccount(Account account) 
	{
		this.d.put(account.getId(),account.clone());
    }
	
    public Account retrieveAccount(String id) 
	{
        return this.d.get(id).clone();
    }

    public void updateAccount(Account account) 
	{
		this.d.put(account.getId(),account.clone());
    }

    public void deleteAccount(String id) 
	{
		this.d.remove(id);
    }

}

