package testpkg;

import java.io.IOException;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Passengertest extends Baseclass {
	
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
	

	@Test
	public void screenshottest() throws IOException
	{
		ob3.screenshotpgm();
	}
	
	@Test
	public void Titletest()
	{
		ob3.Title();
	}

}
