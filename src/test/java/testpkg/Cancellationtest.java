package testpkg;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import utilpkg.Excelutilis;

public class Cancellationtest extends Baseclass {
	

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
	
	@Test(priority=4)
	public void psgdetails()
	{
		ob3.trvldetail("Anjali Mohan","24");
		ob3.trvlcontact("9999999999", "abc@gmail.com");
		System.out.println("Passsenger detail is successfully completed");

	}
	
	@Test(priority=5)
	public void contactdetails()
	{
       ob4.cdetails("Anjali Mohan", "abc@gmail.com", "9876543234", "123456-87654");
       System.out.println("Contact details is successfully completed");

	}

	@Test(priority=6, dataProvider = "pnrData", dependsOnMethods = "contactdetails")
	public void canceltest(String tcid, String pnr)
	{
	    ob5.cancel();
	    ob5.Enternpnr(pnr);
	    ob5.cancelbutton();
	    System.out.println("Datadriven is successfully completed");

	}

	@DataProvider(name = "pnrData")
	public Object[][] getPNRData() throws Exception {
	    return Excelutilis.getData(
	        "C:\\Users\\HP\\OneDrive\\Desktop\\pnrvalues.xlsx",
	        "sheet1"
	    );
	}

}








