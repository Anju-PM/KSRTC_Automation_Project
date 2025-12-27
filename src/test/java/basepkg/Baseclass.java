package basepkg;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import pagepkg.Book;
import pagepkg.Cancellation;
import pagepkg.Feedback;
import pagepkg.Passenger;
import pagepkg.Ticket;
import pagepkg.Trip;

public class Baseclass {
	
	public static WebDriver driver;
	public Book ob;
	public Ticket ob1;
	public Trip ob2;
	public Passenger ob3;
	public Feedback ob4;
	public Cancellation ob5;
	@BeforeClass
	public void setup()
	{
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--incognito");
		
		driver=new ChromeDriver(options);
		driver.get("https://onlineksrtcswift.com/");
		driver.manage().window().maximize();
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		
//		try {
//	        // Wait for popup close button
//	        WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
//	            By.xpath("//*[@id=\"body\"]/div[5]/div/a")   // click the popup close button
//	        ));
//	        closeBtn.click();
//	        System.out.println("Popup closed successfully!");
//
//	    } catch (Exception e) {
//	        System.out.println("No popup found or unable to close.");
//	    }
//		
	}
@BeforeMethod
public void objmethod()
{
	ob= new Book(driver);
	ob1=new Ticket(driver);
	ob2=new Trip(driver);
	ob3=new Passenger(driver);
	ob4=new Feedback(driver);
	ob5=new Cancellation(driver);
}


}
