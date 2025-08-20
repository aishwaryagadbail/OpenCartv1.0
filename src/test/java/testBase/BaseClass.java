package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

// BaseClass will be extended by all test classes
// It contains common setup/teardown methods and utility functions
public class BaseClass 
{
    public static WebDriver driver;  // WebDriver instance (accessible in child classes)
	
    public Logger logger;   // Declares a Logger object (from Log4j2 library)

    public Properties prop;
    
 // This method runs before all tests in the class
 @BeforeClass(groups= {"Sanity", "Regression","Master"})
 @Parameters({"os","browser"})
//This method will receive values for "os" and "browser" from testng.xml
public void setup(String os, String br) throws IOException 
{
	 //loading config.properties file
	 FileReader file = new FileReader("./src//test//resources//config.properties");
	 prop = new Properties();
	 prop.load(file);
	 
	 
	 // 'os' → Operating System name passed from testng.xml (e.g., Windows, Mac, Linux)
	 // 'br' → Browser name passed from testng.xml (e.g., Chrome, Firefox, Edge)

     // Initialize the logger for the current class
     // "this.getClass()" means: attach logs specifically to this test class
     	logger = LogManager.getLogger(this.getClass());
    	
     	//ignore this it is for selenium grid 
     	//OS
     	/*if (prop.getProperty("Execution_env").equalsIgnoreCase("remote"))
     	{
            DesiredCapabilities cap = new DesiredCapabilities();

            if(os.equalsIgnoreCase("windows"))
            {
            	cap.setPlatform(Platform.WIN10);
            }
            else
            {
            	System.out.println("No Matching OS");
            	return;
            }
            
            //Browser
            switch(br.toLowerCase())
            {
            case "chrome" : driver = new ChromeDriver(); break;
         	case "edge" : driver = new EdgeDriver(); break;
         	case "firefox" : driver = new FirefoxDriver(); break;
         	default: System.out.println("Invalid browser name return;");
            }
            
            driver = new RemoteWebDriver(new URL("http://192.168.1.14:4444"), cap);    
     	} */

                        
     	
     	
     	
     // Launch browser
     	switch(br.toLowerCase())
     	{
     	case "chrome" : driver = new ChromeDriver(); break;
     	case "edge" : driver = new EdgeDriver(); break;
     	case "firefox" : driver = new FirefoxDriver(); break;
     	default: System.out.println("Invalid browser name"); return;
     	}
		
     	
        // Delete all cookies to start fresh
        driver.manage().deleteAllCookies();

        // Set implicit wait (max time to wait for locating elements)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Navigate to application URL
        //driver.get("https://tutorialsninja.com/demo/");  //==> normal way
        driver.get(prop.getProperty("appurl"));  //==> reading url from properties file
        // Maximize browser window
        driver.manage().window().maximize();
    }
	
    // This method runs after all tests in the class
    @AfterClass(groups= {"Sanity", "Regression","Master"})
    public void tearDown()
    {
        // Close browser and end WebDriver session
        driver.quit();
    }
	
    // =================== Utility Methods ===================
    
    // Generates a random alphabetic string (5 letters)
    // Example: "ABXYZ"
    public String randomString() {
        String generatedstring = RandomStringUtils.randomAlphabetic(5);
        return generatedstring;
    }

    // Generates a random numeric string (10 digits)
    // Example: "9876543210"
    public String randomNumber() {
        String generatednumber = RandomStringUtils.randomNumeric(10);
        return generatednumber;
    }

    // Generates a random alphanumeric-like string for passwords/emails
    // (3 letters + "@" + 3 numbers)
    // Example: "abc@123"
    public String randomAlphaNumeric() {
        String generatedstring = RandomStringUtils.randomAlphabetic(3);  // e.g. "abc"
        String generatednumber = RandomStringUtils.randomNumeric(3);     // e.g. "123"
        return (generatedstring + "@" + generatednumber);                // "abc@123"
    }

    public String captureScreen(String tname) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

        TakesScreenshot takeScreenshot = (TakesScreenshot) driver;
        File sourceFile = takeScreenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);

        FileUtils.copyFile(sourceFile, targetFile);

        return targetFilePath;
    }
}