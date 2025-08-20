package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

// Test class for verifying Account Registration functionality in OpenCart
public class TC001_AccountRegistrationTest extends BaseClass
{
	
	@Test(groups={"Regression", "Master"})
	public void verify_account_registration()
	{
		logger.info("***** Starting TC001_AccountRegistrationTest *****");
		
		try
		{
		// Create object of HomePage and navigate to registration page
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();   // Click "My Account" link
		
		logger.info("***** Clicked on MyAccount link *****");
		
		hp.clickRegister();    // Click "Register" link under My Account
		
		logger.info("***** Clicked on Register Link *****");
		
		// Create object of AccountRegistrationPage to interact with registration form
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);

		logger.info("***** Providing Customer Details *****");
		
		// Set First Name with a randomly generated string (converted to uppercase)
		regpage.setFirstName(randomString().toUpperCase());

		// Set Last Name with another randomly generated string (converted to uppercase)
		regpage.setLastName(randomString().toUpperCase());

		// Set Email with a randomly generated string + "@gmail.com"
		// Example: "abcxyz@gmail.com"
		regpage.setEmail(randomString() + "@gmail.com");

		// Set Telephone with a randomly generated number
		regpage.setTelephone(randomNumber());

		// Generate a random alphanumeric string to be used as password
		String password = randomAlphaNumeric();

		// Set Password field with the generated password
		regpage.setPassword(password);

		// Set Confirm Password field with the same password to match
		regpage.setConfirmPassword(password);

		// Agree to Privacy Policy (checkbox)
		regpage.setPrivacyPolicy();

		// Click on Continue button to submit the form
		regpage.clickContinue();
		
		logger.info("***** Validating Expected Message *****");

		// Capture the confirmation message displayed after successful registration
		String confmsg = regpage.getConfirmationMsg();
		//System.out.println("Confirmation Message: " + confmsg);
		
		if (confmsg.equals("Your Account Has Been Created!"))   //To FAILS ==> "Your cccount Has Been Created!"
		{
			Assert.assertTrue(true);
		}
		
		else
		{
			logger.error("***** Test Failed *****");
			logger.debug("*** Debug Logs ***");
			Assert.assertTrue(false);
		}
		
		// Validate the confirmation message with expected text
		
		}
		
		catch (Exception e)
		{
			Assert.fail();
			
		}
		
		logger.info("***** Finished TC001_AccountRegistrationTest *****");
		
	}
	
}