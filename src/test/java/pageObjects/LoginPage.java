package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage

{

	public LoginPage(WebDriver driver) 
	{
		super(driver);
		// TODO Auto-generated constructor stub
	}

	// Locate the "Email Address" input field using XPath
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement txtEmailAddress;

	// Locate the "Password" input field using XPath
	@FindBy(xpath = "//input[@id='input-password']")
	WebElement txtPassword;

	// Locate the "Login" button using XPath
	@FindBy(xpath = "//input[@value='Login']")
	WebElement btnLogin;


	// Method to enter email into the email text box
	public void setEmail(String email) {
	    txtEmailAddress.sendKeys(email);
	}

	// Method to enter password into the password text box
	public void setPassword(String pwd) {
	    txtPassword.sendKeys(pwd);
	}

	// Method to click the Login button
	public void clickLogin() {
	    btnLogin.click();
	}

	
	
}
