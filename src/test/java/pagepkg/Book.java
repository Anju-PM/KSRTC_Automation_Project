package pagepkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Book {
	
		
		WebDriver driver;
		@FindBy(xpath="//*[@id=\"body\"]/div[5]/div/a")WebElement popup;
		@FindBy(xpath="//*[@id=\"fromCity_chosen\"]/a/span")WebElement from;
		@FindBy(xpath="//*[@id=\"fromCity_chosen\"]/div/div/input")WebElement search;
	    //@FindBy(xpath="//*[@id=\"fromCity_chosen\"]/div/ul/li[370]")WebElement choose;
		@FindBy(xpath="//*[@id=\"toCity_chosen\"]/a/span")WebElement to;
		@FindBy(xpath="//*[@id=\"toCity_chosen\"]/div/div/input")WebElement search1;
		@FindBy(xpath="//*[@id=\"departDate\"]")WebElement cal;
		@FindBy(xpath="//*[@id=\"submitSearch\"]")WebElement sub;
		
		
		public Book(WebDriver driver)
		{
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		
		public void fromdetails(String fromname)
		{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			 wait.until(ExpectedConditions.elementToBeClickable(popup)).click();
			 WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		      wait.until(ExpectedConditions.elementToBeClickable(from)).click();
		      search.sendKeys(fromname);
		      wait.until(ExpectedConditions.presenceOfElementLocated(
		    	        By.xpath("//*[@id='fromCity_chosen']//li[contains(@class,'active-result')]")
		    	    ));

		    	    WebElement cityOption = wait.until(
		    	        ExpectedConditions.elementToBeClickable(
		    	            By.xpath(
		    	                "//*[@id='fromCity_chosen']//li[normalize-space()='" + fromname + "']"
		    	            )
		    	        )
		    	    );

		    	    cityOption.click();
		}
		
		public void todetails(String toname)
		{
			     WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			     wait.until(ExpectedConditions.elementToBeClickable(to)).click();
			     search1.sendKeys(toname);

	             WebElement palakkad = wait.until(
	             ExpectedConditions.elementToBeClickable(
	             By.xpath("//li[contains(@class,'active-result') and normalize-space()='Palakkad']")
	            )
	          );

	         palakkad.click();
		}
		     	
		
		public void calendar()
		{
			cal.click();
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement jan12 = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[@id=\"ui-datepicker-div\"]/div[2]/table/tbody/tr[3]/td[2]/a")		
           ));
           jan12.click();
          }
		public void submit()
		{
			sub.click();
		}
}


