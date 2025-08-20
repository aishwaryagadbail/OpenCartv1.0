package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

//POM class contains 3 things
//constructor - name same as class name ...it takes driver
//locator
//action class

//HomePage class represents the "Home Page" of the application
//It follows the Page Object Model (POM) design and extends BasePage
public class HomePage extends BasePage 
{
 // Declare WebDriver instance (INHERITED from BasePage)
 WebDriver driver;

 // Constructor of HomePage
 // Accepts WebDriver instance from test class and passes it to the parent (BasePage)
 public HomePage(WebDriver driver) 
 {
     super(driver);   // Calls the constructor of BasePage
 }

 // Locate "My Account" link on the page using XPath
 @FindBy(xpath = "//span[normalize-space()='My Account']")
 WebElement lnkMyAccount;

 // Locate "Register" link on the page using XPath
 @FindBy(xpath = "//a[normalize-space()='Register']")
 WebElement lnkRegister;

 // Locate "Login" link on the page using XPath
 @FindBy(linkText = "Login")
 WebElement linklogin;
 
 // Method to click on "My Account" link
 public void clickMyAccount() 
 {
     lnkMyAccount.click();
 }

 // Method to click on "Register" link
 public void clickRegister() 
 {
     lnkRegister.click();
 }
 
//Method to click on "Login" link
public void clickLogin() 
{
	linklogin.click();
}
 
}