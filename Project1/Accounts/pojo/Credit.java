package pojo;

import java.math.BigDecimal;

public class Credit extends Account 
{

    private BigDecimal b;

    public Credit(String id, BigDecimal b) 
	{
        super(id);
        this.b = b;
    }
	
	
	
	
	// Getters and Setters
	
    public BigDecimal getCreditBalance() 
	{
        return this.b;
    }

    public void setCreditBalance(BigDecimal b) 
	{
        this.b = b;
    }
	
	
	
	@Override
	public Account clone()
	{
		return new Credit(super.getId(),this.b);
	}


}
