package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Tickettest extends Baseclass {
	
	@Test(priority=1)
	public void bookingtest()
	{
		ob.fromdetails("Vytilla Hub");	
		ob.todetails("Palakkad");
		ob.calendar();
		ob.submit();
	}
	
	
	@Test(priority=2)
	public void tickets()
	{
		ob1.ticketdetails();
		ob1.filter();
	}

}
