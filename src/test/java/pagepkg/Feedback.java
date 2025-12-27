package pagepkg;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Feedback {
	
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"outerWrapper\"]/div[2]/div[1]/ul/li[3]/a")WebElement feedback;
	@FindBy(xpath="//input[@name='name']")WebElement cname;
	@FindBy(xpath="//input[@name='email']")WebElement cmail;
	@FindBy(xpath="//input[@name='contactNo']")WebElement cphn;
	@FindBy(xpath="//input[@name='pnrNo']")WebElement cpnr;
	@FindBy(xpath="//input[@name='submitFeedback']")WebElement sub;
	@FindBy(xpath="//*[@id=\"restautantHalt_4\"]")WebElement star;
	@FindBy(xpath="//*[@id=\"body\"]/div[2]/div/div/div/div/div[1]")WebElement cross;
	
	public Feedback(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void cdetails(String cnm,String cemail,String cphone,String cpnrno)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		 wait.until(ExpectedConditions.elementToBeClickable(feedback)).click();
		 wait.until(ExpectedConditions.visibilityOf(cname)).sendKeys(cnm);
		 wait.until(ExpectedConditions.visibilityOf(cmail)).sendKeys(cemail);
		 wait.until(ExpectedConditions.visibilityOf(cphn)).sendKeys(cphone);
		 wait.until(ExpectedConditions.visibilityOf(cpnr)).sendKeys(cpnrno);
		 wait.until(ExpectedConditions.elementToBeClickable(sub)).click();
		 Alert a= driver.switchTo().alert();
		 a.accept();
		 wait.until(ExpectedConditions.elementToBeClickable(star)).click();
		 wait.until(ExpectedConditions.elementToBeClickable(sub)).click();
		 wait.until(ExpectedConditions.elementToBeClickable(cross)).click();
		
	}

}
