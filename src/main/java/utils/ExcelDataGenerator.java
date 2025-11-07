package utils;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelDataGenerator {
    
    public static void createAuthenticationExcelFile(String filePath) throws IOException {
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("TC-001");
        
        // Create header row
        XSSFRow headerRow = sheet.createRow(0);
        XSSFCell headerCell1 = headerRow.createCell(0);
        headerCell1.setCellValue("username");
        XSSFCell headerCell2 = headerRow.createCell(1);
        headerCell2.setCellValue("password");
        XSSFCell headerCell3 = headerRow.createCell(2);
        headerCell3.setCellValue("testType");
        
        // Valid test cases
        // Student - valid
        XSSFRow row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue("student1@library.com");
        row1.createCell(1).setCellValue("password");
        row1.createCell(2).setCellValue("valid");
        
        // Admin - valid
        XSSFRow row2 = sheet.createRow(2);
        row2.createCell(0).setCellValue("super@admin.com");
        row2.createCell(1).setCellValue("password");
        row2.createCell(2).setCellValue("valid");
        
        // Invalid test cases
        // Invalid username, valid password
        XSSFRow row3 = sheet.createRow(3);
        row3.createCell(0).setCellValue("invalid@user.com");
        row3.createCell(1).setCellValue("password");
        row3.createCell(2).setCellValue("invalid");
        
        // Valid username, invalid password
        XSSFRow row4 = sheet.createRow(4);
        row4.createCell(0).setCellValue("student1@library.com");
        row4.createCell(1).setCellValue("wrongpassword");
        row4.createCell(2).setCellValue("invalid");
        
        // Invalid username, invalid password
        XSSFRow row5 = sheet.createRow(5);
        row5.createCell(0).setCellValue("wrong@email.com");
        row5.createCell(1).setCellValue("wrongpass");
        row5.createCell(2).setCellValue("invalid");
        
        // Empty username, valid password
        XSSFRow row6 = sheet.createRow(6);
        row6.createCell(0).setCellValue("");
        row6.createCell(1).setCellValue("password");
        row6.createCell(2).setCellValue("invalid");
        
        // Valid username, empty password
        XSSFRow row7 = sheet.createRow(7);
        row7.createCell(0).setCellValue("student1@library.com");
        row7.createCell(1).setCellValue("");
        row7.createCell(2).setCellValue("invalid");
        
        // Auto-size columns
        sheet.autoSizeColumn(0);
        sheet.autoSizeColumn(1);
        sheet.autoSizeColumn(2);
        
        // Create directory if it doesn't exist
        File file = new File(filePath);
        file.getParentFile().mkdirs();
        
        // Write to file
        FileOutputStream fileOut = new FileOutputStream(file);
        workbook.write(fileOut);
        fileOut.close();
        workbook.close();
        
        System.out.println("Excel file created successfully at: " + filePath);
        System.out.println("  - Contains both valid and invalid login test cases");
    }
}

