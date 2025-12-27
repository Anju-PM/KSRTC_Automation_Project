package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Cancellation {
	
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"outerWrapper\"]/div[2]/div[1]/ul/li[2]/a")WebElement can;
	@FindBy(xpath="//*[@id=\"pnrNo\"]")WebElement cpnr;
	@FindBy(xpath="//*[@id=\"body\"]/div[2]/div/div/div/form/div/div/div[2]/div[5]/input")WebElement canbtn;
	
	public Cancellation (WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void cancel()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		 wait.until(ExpectedConditions.elementToBeClickable(can)).click();
	}
	
	public void Enternpnr(String pnr)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		//wait.until(ExpectedConditions.visibilityOf(cpnr)).sendKeys(pnr);
		wait.until(ExpectedConditions.visibilityOf(cpnr));
        cpnr.clear();
        cpnr.sendKeys(pnr);
	}
	
	public void cancelbutton()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(canbtn)).click();
	}


}

