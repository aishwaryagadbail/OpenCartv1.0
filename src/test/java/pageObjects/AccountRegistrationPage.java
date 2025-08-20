package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


/**
 * Page Object Model (POM) class for the Account Registration Page.
 * <p>
 * This class contains web element locators and methods 
 * for interacting with the registration form.
 * It extends {@link BasePage} to inherit common page functionalities.
 */
public class AccountRegistrationPage extends BasePage {

    /**
     * Constructor to initialize the driver and call the parent BasePage constructor.
     *
     * @param driver the WebDriver instance used to interact with the page
     */
    public AccountRegistrationPage(WebDriver driver) {
        super(driver);
    }

    // ----------- Locators (WebElements) -----------

    @FindBy(xpath = "//input[@id='input-firstname']")
    WebElement txtFirstname;   // First Name input field

    @FindBy(xpath = "//input[@id='input-lastname']")
    WebElement txtLastname;    // Last Name input field

    @FindBy(xpath = "//input[@id='input-email']")
    WebElement txtEmail;       // Email input field

    @FindBy(xpath = "//input[@id='input-telephone']")
    WebElement txtTelephone;   // Telephone number input field

    @FindBy(xpath = "//input[@id='input-password']")
    WebElement txtPassword;    // Password input field

    @FindBy(xpath = "//input[@id='input-confirm']")
    WebElement txtConfirmPassword;   // Confirm Password input field

    @FindBy(xpath = "//input[@name='agree']")
    WebElement chkPolicy;      // Privacy policy checkbox

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement btnContinue;    // Continue button

    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement msgConfirmation;   // Success message after registration


    // ----------- Action Methods -----------

    /**
     * Enters the first name in the registration form.
     *
     * @param fname the first name to enter
     */
    public void setFirstName(String fname) {
        txtFirstname.sendKeys(fname);
    }

    /**
     * Enters the last name in the registration form.
     *
     * @param lname the last name to enter
     */
    public void setLastName(String lname) {
        txtLastname.sendKeys(lname);
    }

    /**
     * Enters the email in the registration form.
     *
     * @param email the email to enter
     */
    public void setEmail(String email) {
        txtEmail.sendKeys(email);
    }

    /**
     * Enters the telephone number in the registration form.
     *
     * @param tel the telephone number to enter
     */
    public void setTelephone(String tel) {
        txtTelephone.sendKeys(tel);
    }

    /**
     * Enters the password in the registration form.
     *
     * @param pwd the password to enter
     */
    public void setPassword(String pwd) {
        txtPassword.sendKeys(pwd);
    }

    /**
     * Enters the confirmation password in the registration form.
     *
     * @param pwd the confirm password to enter
     */
    public void setConfirmPassword(String pwd) {
        txtConfirmPassword.sendKeys(pwd);
    }
    
    /**
     * Clicks the privacy policy checkbox.
     */
    public void setPrivacyPolicy() {
        chkPolicy.click();
    }
    
    /**
     * Clicks the Continue button to submit the registration form.
     */
    public void clickContinue() {
        btnContinue.click();
    }
    

    // ----------- Utility Method -----------

    /**
     * Gets the confirmation message after account creation.
     *
     * @return the success message if available, 
     *         otherwise the exception message
     */
    public String getConfirmationMsg() {
        try {
            return (msgConfirmation.getText());
        } catch (Exception e) {
            return (e.getMessage());
        }
    }

}
