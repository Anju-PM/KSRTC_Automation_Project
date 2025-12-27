package pagepkg;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Passenger {
	
		
		WebDriver driver;
		@FindBy(xpath="//input[@placeholder='Name']")WebElement name;
		@FindBy(xpath="//input[contains(@name,'paxAge')]")WebElement age;
		@FindBy(xpath="//*[@id=\"checkoutForm\"]/div[2]/div[1]/div[1]/div/div[4]/div/input")WebElement gender;
		@FindBy(xpath="//*[@id=\"checkoutForm\"]/div[2]/div[1]/div[1]/div/div[4]/div/div/div[3]")WebElement female;
		@FindBy(xpath="//*[@id=\"checkoutForm\"]/div[2]/div[1]/div[2]")WebElement pay;
		@FindBy(xpath="//input[@name='mobileNo']")WebElement mob;
		@FindBy(xpath="//input[@name='email']")WebElement mail;
		@FindBy(xpath="//*[@id=\"checkoutForm\"]/div[2]/div[2]/div[2]")WebElement pay1;
		@FindBy(xpath="//*[@id=\"seamless-checkout-wrapper\"]/div[1]/div/div[2]/span[5]")WebElement home;
		@FindBy(xpath="//*[@id=\"body\"]/div[5]/div/a")WebElement popup;
		
	public Passenger(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	public void trvldetail(String nam,String ag)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(name)).sendKeys(nam);
        wait.until(ExpectedConditions.visibilityOf(age)).sendKeys(ag);
        wait.until(ExpectedConditions.elementToBeClickable(gender)).click();
        wait.until(ExpectedConditions.elementToBeClickable(female)).click();
        wait.until(ExpectedConditions.elementToBeClickable(pay)).click();
	}
	
	public void trvlcontact(String mobi,String email)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		 wait.until(ExpectedConditions.visibilityOf(mob)).sendKeys(mobi);
	     wait.until(ExpectedConditions.visibilityOf(mail)).sendKeys(email);
	     wait.until(ExpectedConditions.elementToBeClickable(pay1)).click();
	     wait.until(ExpectedConditions.elementToBeClickable(home)).click();
	     wait.until(ExpectedConditions.elementToBeClickable(popup)).click();
	     
	}
	

	public void screenshotpgm() throws IOException
	{
		File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("C:\\Users\\HP\\OneDrive\\Desktop\\Selenium Works\\Eclipse\\Screenshot\\home1.png"));
		System.out.println("Successfully saved");

	}
	
	public void Title()
	{
		String actualTitle = driver.getTitle();
		String expectedTitle = "KSRTC-SWIFT | ENTE KSRTC Neo-oprs | KSRTC SWIFT Buses Online Reservation";
		Assert.assertEquals(actualTitle, expectedTitle, "Title does not match");

	}

}
