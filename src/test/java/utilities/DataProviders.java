package utilities;

import java.io.IOException;
import org.testng.annotations.DataProvider;

public class DataProviders {

    // DataProvider for Login data
    @DataProvider(name = "LoginData")   // Name used to call this DataProvider in test methods
    public String[][] getData() throws IOException 
    {
        // Path of the Excel file containing login test data
        String path = "C:\\Automation\\selenium-java-4.25.0\\OpenCartv1.0\\testData\\OpenCart_LoginData.xlsx"; 
        
        // Create object of ExcelUtility to read Excel file
        ExcelUtility xlutil = new ExcelUtility(path);

        // Get total number of rows from Sheet1
        int totalrows = xlutil.getRowCount("Sheet1");
        
        // Get total number of columns from 1st row (index 1)
        int totalcols = xlutil.getCellCount("Sheet1", 1);

        // Create a two-dimensional array to store login data
        // Size = [rows][columns] (excluding header row)
        String logindata[][] = new String[totalrows][totalcols]; 

        // Loop through each row and column to read Excel data
        for (int i = 1; i <= totalrows; i++)   // Row loop starts from 1 (ignores header row at 0)
        {
            for (int j = 0; j < totalcols; j++)  // Column loop
            {
                // Read data from Excel and store in array
                logindata[i - 1][j] = xlutil.getCellData("Sheet1", i, j); 
            }
        }

        // Return 2D array of login data (used by TestNG test methods)
        return logindata; 
    }
}
