package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.*;   // Apache POI classes for Excel .xlsx files
import org.apache.poi.ss.usermodel.*;     // Common interfaces (Cell, Row, Sheet, etc.)

// Utility class to handle Excel operations (read/write data)
public class ExcelUtility 
{
    // Global variables used across methods
    public FileInputStream fi;      // to read Excel file
    public FileOutputStream fo;     // to write into Excel file
    public XSSFWorkbook workbook;   // represents the whole Excel workbook
    public XSSFSheet sheet;         // represents a sheet in workbook
    public XSSFRow row;             // represents a row in sheet
    public XSSFCell cell;           // represents a cell in row
    public CellStyle style;         // used for formatting cells (like color)
    String path;                    // path of Excel file

    // Constructor: accepts Excel file path when creating object
    public ExcelUtility(String path) 
    {
        this.path = path;
    }

    // ----------------- Read Methods -----------------

    // Method: Get total number of rows in a sheet
    public int getRowCount(String sheetName) throws IOException 
    {
        fi = new FileInputStream(path);             // open file
        workbook = new XSSFWorkbook(fi);            // load workbook
        sheet = workbook.getSheet(sheetName);       // load specific sheet
        int rowcount = sheet.getLastRowNum();       // get last row index (0-based)
        workbook.close();                           // close workbook
        fi.close();                                 // close file input stream
        return rowcount;                            // return total rows
    }
    
    // Method: Get total number of cells (columns) in a specific row
    public int getCellCount(String sheetName, int rownum) throws IOException 
    {
        fi = new FileInputStream(path);                 // open file
        workbook = new XSSFWorkbook(fi);                // load workbook
        sheet = workbook.getSheet(sheetName);           // load specific sheet
        row = sheet.getRow(rownum);                     // select row
        int cellcount = row.getLastCellNum();           // get total number of cells
        workbook.close();                               // close workbook
        fi.close();                                     // close file
        return cellcount;                               // return number of cells
    }
    
    // Method: Get data from a specific cell (row & column)
    public String getCellData(String sheetName, int rownum, int colnum) throws IOException 
    {
        fi = new FileInputStream(path);                 // open file
        workbook = new XSSFWorkbook(fi);                // load workbook
        sheet = workbook.getSheet(sheetName);           // select sheet
        row = sheet.getRow(rownum);                     // select row
        cell = row.getCell(colnum);                     // select cell
        
        // DataFormatter helps to read any type of data (String, Number, Date) as text
        DataFormatter formatter = new DataFormatter();
        String data;
        try {
            data = formatter.formatCellValue(cell);     // get cell value
        } catch (Exception e) 
        {
            data = "";                                  // return empty if cell is null
        }

        workbook.close();
        fi.close();
        return data;                                    // return cell data
    }

    // ----------------- Write Methods -----------------

    // Method: Write data into a specific cell
    public void setCellData(String sheetName, int rownum, int colnum, String data) throws IOException 
    {

        File xlfile = new File(path);

        // If Excel file does not exist, create a new empty file
        if (!xlfile.exists()) 
        {
            workbook = new XSSFWorkbook();   // create new workbook
            fo = new FileOutputStream(path);
            workbook.write(fo);                          // save file
            
        }

        // Open existing file
        FileInputStream fi = new FileInputStream(path);
        XSSFWorkbook workbook = new XSSFWorkbook(fi);

        // If sheet does not exist, create a new one
        if (workbook.getSheetIndex(sheetName) == -1) {
            workbook.createSheet(sheetName);
        }
        Sheet sheet = workbook.getSheet(sheetName);

        // If row does not exist, create a new one
        Row row = sheet.getRow(rownum);
        if (row == null) {
            row = sheet.createRow(rownum);
        }

        // Create the cell and set its value
        Cell cell = row.createCell(colnum);
        cell.setCellValue(data);

        // Write the changes back to the file
        FileOutputStream fo = new FileOutputStream(path);
        workbook.write(fo);

        workbook.close();
        fo.close();
        fi.close();
    }


    // ----------------- Formatting Methods -----------------

    // Method: Fill cell with Green color (used for PASS results)
    public void fillGreenColor(String sheetName, int rownum, int colnum) throws IOException {
        fi=new FileInputStream(path);
        workbook=new XSSFWorkbook(fi);
        sheet=workbook.getSheet(sheetName);
        row=sheet.getRow(rownum);
        cell=row.getCell(colnum);
        
        style=workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(style);
        workbook.write(fo);
        workbook.close();
        fi.close();
        fo.close();
    }
    
    // Method: Fill cell with Red color (used for FAIL results)
    public void fillRedColor(String sheetName, int rownum, int colnum) throws IOException {
        fi=new FileInputStream(path);
        workbook=new XSSFWorkbook(fi);
        sheet=workbook.getSheet(sheetName);
        row=sheet.getRow(rownum);
        cell=row.getCell(colnum);
        
        style=workbook.createCellStyle();
        style.setFillForegroundColor(IndexedColors.RED.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(style);
        workbook.write(fo);
        workbook.close();
        fi.close();
        fo.close();
    }
}
