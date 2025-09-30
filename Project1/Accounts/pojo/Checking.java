package pojo;

import java.math.BigDecimal;

public class Checking extends Account 
{

    private BigDecimal b;

    public Checking(String id, BigDecimal b) 
	{
        super(id);
        this.b = b;
    }
	
	
	
	
	// Getters and Setters
 
    public BigDecimal getCheckingBalance() 
	{
        return this.b;
    }

    public void setCheckingBalance(BigDecimal b) 
	{
        this.b = b;
    }
	
	
	@Override
	public Account clone()
	{
		return new Checking(super.getId(),this.b);
	}
}
