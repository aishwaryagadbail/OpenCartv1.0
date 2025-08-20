package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

//Parent class

public class BasePage 
//Base contains only constructor
{

	WebDriver driver;   // <-- variable (instance variable / class member)

	public BasePage(WebDriver driver)   // <-- constructor
	{
	    this.driver = driver;           // <-- assigning constructor parameter to instance variable
	    PageFactory.initElements(driver, this);  // <-- Initializes all the @FindBy elements in the Page Object class.
	    											//So you don’t need to write driver.findElement(...) repeatedly.
	}
	
	
	
	
	
	
}
