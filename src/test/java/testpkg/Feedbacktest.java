package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Feedbacktest extends Baseclass {
	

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
	
	@Test(priority=3)
	public void triptbook()
	{
		ob2.Tripping();
	}
	
	@Test(priority=4)
	public void psgdetails()
	{
		ob3.trvldetail("Anjali Mohan","24");
		ob3.trvlcontact("9999999999", "abc@gmail.com");
	}
	
	@Test(priority=5)
	public void contactdetails()
	{
		ob4.cdetails("Anjali Mohan", "abc@gmail.com", "9876543234", "123456-87654");
	}


}
