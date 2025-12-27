package testpkg;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Booktest extends Baseclass {
	
		@Test
		public void Booking()
		{	
		ob.fromdetails("Vytilla Hub");	
		ob.todetails("Palakkad");
		ob.calendar();
		ob.submit();
		}
	}

