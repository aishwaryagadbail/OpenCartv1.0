package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

// Test Case: Verify login functionality
public class TC002_LoginTest extends BaseClass
{
    @Test(groups={"Sanity", "Master"})
    public void verify_login()
    {
        // Start logging this test execution
        logger.info("***** Starting TC002_LoginTest *****");
    
        try
        {
            // -------- Step 1: Navigate to Login Page --------
            HomePage hp = new HomePage(driver);   // Create HomePage object
            hp.clickMyAccount();                  // Click on "My Account" dropdown
            hp.clickLogin();                      // Click on "Login" option
            
            // -------- Step 2: Enter Login Credentials --------
            LoginPage lp = new LoginPage(driver); // Create LoginPage object
            // Fetch values from config.properties instead of hardcoding
            lp.setEmail(prop.getProperty("emailid"));     // Enter email from properties file
            lp.setPassword(prop.getProperty("password")); // Enter password from properties file
            lp.clickLogin();                              // Click on Login button
            
            // -------- Step 3: Verify My Account Page --------
            MyAccountPage myacc = new MyAccountPage(driver);  
            boolean targetPage = myacc.isMyAccountPageExists(); // Check if "My Account" page exists
            
            // Assertion: If My Account page is displayed, test passes
            Assert.assertTrue(targetPage, "Login failed: My Account page not displayed!");
        }
        catch (Exception e)
        {
            // If any exception occurs, mark test as failed
            Assert.fail("Exception occurred during login test: " + e.getMessage());
}
        
        // End logging this test execution
        logger.info("***** Finished TC002_LoginTest *****");
    }
}
