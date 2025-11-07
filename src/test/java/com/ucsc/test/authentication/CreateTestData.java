package com.ucsc.test.authentication;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import utils.ExcelDataGenerator;

import java.io.File;
import java.io.IOException;

public class CreateTestData {
    
    @BeforeSuite
    public void createExcelTestData() throws IOException {
        String projectPath = System.getProperty("user.dir");
        String excelPath = projectPath + File.separator + "src" + File.separator + "test" + 
                          File.separator + "resources" + File.separator + "TestData" + 
                          File.separator + "authentication.xlsx";
        
        // Create Excel file with test data
        ExcelDataGenerator.createAuthenticationExcelFile(excelPath);
    }
    
    @Test
    public void dummyTest() {
        // This is just to ensure the BeforeSuite runs
    }
}

