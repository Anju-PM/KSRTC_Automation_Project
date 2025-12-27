package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Triptest extends Baseclass{
	

	@Test(priority=1)
	public void bookingtest()
	{
		ob.fromdetails("Vytilla Hub");	
		ob.todetails("Palakkad");
		ob.calendar();
		ob.submit();
		System.out.println("Booking test is successfully completed");
	}
	
	
	@Test(priority=2)
	public void tickets()
	{
		ob1.ticketdetails();
		ob1.filter();
		System.out.println("Ticket test is successfully completed");
	}
	
	@Test(priority=3)
	public void triptbook()
	{
		ob2.Tripping();
		System.out.println("Trip test is successfully completed");
	}

}
