package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/// Page Object class representing the "My Account" page
public class MyAccountPage extends BasePage
{
    // Constructor: It will call the parent class (BasePage) constructor
    // and pass the WebDriver instance to it
    public MyAccountPage(WebDriver driver) 
    {
        super(driver);   // Calls BasePage constructor to initialize driver
    }

    // Locate the heading element of "My Account" page using XPath
    @FindBy(xpath = "//h2[text()='My Account']")  
    WebElement msgHeading;
    
    @FindBy(xpath = "//div[@class='list-group']//a[text()='Logout']")
    WebElement lnkLogout;
    
    // Method to verify whether "My Account" page exists
    public boolean isMyAccountPageExists()
    {
        try
        {
            // If the heading is displayed, return true
            return (msgHeading.isDisplayed());
        }
        catch (Exception e)
        {
            // If element is not found or any exception occurs, return false
            return false;
        }
    }
    
    public void clickLogout()
    {
    	lnkLogout.click();
    }  
    
}
 