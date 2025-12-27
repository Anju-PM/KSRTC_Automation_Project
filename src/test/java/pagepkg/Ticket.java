package pagepkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Ticket {
	
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[2]/section[2]/div[1]/div[2]/div")WebElement bustype;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[2]/section[2]/div[1]/div[2]/div[2]/div[2]/label[2]")WebElement nonac;
    @FindBy(xpath="//*[@id=\"root\"]/div/div[2]/section[2]/div[1]/div[3]/div")WebElement dep;
    @FindBy(xpath="//*[@id=\"root\"]/div/div[2]/section[2]/div[1]/div[3]/div[2]/div[2]/div[2]")WebElement aftrnoon;
    @FindBy(xpath=("//*[@id=\"root\"]/div/div[2]/section[2]/div[1]/div[4]/div"))WebElement type;
    @FindBy(xpath="//*[@id=\"root\"]/div/div[2]/section[2]/div[1]/div[4]/div[2]/div[2]/label[2]")WebElement fast;
    @FindBy(xpath="//*[@id=\"root\"]/div/div[2]/div[2]/div/div[2]/div[4]")WebElement seat;
	public Ticket(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	

	public void ticketdetails()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		WebElement element = wait.until(
		    ExpectedConditions.presenceOfElementLocated(
		        By.xpath("//*[@id=\"root\"]/div/div[2]/section[2]/div[1]/div[1]/div")
		    )
		);
		element.click();
	}
	
	public void filter()
	{
		
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		    wait.until(ExpectedConditions.elementToBeClickable(bustype)).click();
		    wait.until(ExpectedConditions.elementToBeClickable(nonac)).click();
		    wait.until(ExpectedConditions.elementToBeClickable(dep)).click();
		    wait.until(ExpectedConditions.elementToBeClickable(aftrnoon)).click();
		    wait.until(ExpectedConditions.elementToBeClickable(type)).click();
		    wait.until(ExpectedConditions.elementToBeClickable(fast)).click();
		    wait.until(ExpectedConditions.elementToBeClickable(type)).click();
		    wait.until(ExpectedConditions.elementToBeClickable(seat)).click();
	}
	
}
