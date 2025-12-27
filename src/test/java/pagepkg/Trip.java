package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Trip {
	
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[2]/div[2]/div[2]/div[2]/div[1]/div/div[6]/div[2]")WebElement seatno;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[2]/div[2]/div[2]/div[2]/div[2]/div[1]/div[1]/div[3]/div/div[1]")WebElement pick;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[2]/div[2]/div[2]/div[2]/div[2]/div[1]/div[2]/div[1]")WebElement drop;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[2]/div[2]/div[2]/div[2]/div[2]/div[3]/div/div[2]")WebElement pkd;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]")WebElement details;

public Trip(WebDriver driver)
{
	this.driver=driver;
	PageFactory.initElements(driver,this);
}

public void Tripping()
{
	
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    wait.until(ExpectedConditions.elementToBeClickable(seatno)).click();
	    wait.until(ExpectedConditions.elementToBeClickable(pick)).click();
	    wait.until(ExpectedConditions.elementToBeClickable(drop)).click();
	    wait.until(ExpectedConditions.elementToBeClickable(pkd)).click();
	    wait.until(ExpectedConditions.elementToBeClickable(details)).click();
}

}
