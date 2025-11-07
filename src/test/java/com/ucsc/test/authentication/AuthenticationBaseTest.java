package com.ucsc.test.authentication;

import com.ucsc.test.WebDriverBaseTest;
import org.testng.annotations.BeforeClass;

import java.io.File;

public class AuthenticationBaseTest extends WebDriverBaseTest {

    @BeforeClass
    public void readDataSourcePath(){
        // Use relative path that works across different machines
        String projectPath = System.getProperty("user.dir");
        dataSourcePath = projectPath + File.separator + "src" + File.separator + "test" + 
                        File.separator + "resources" + File.separator + "TestData" + 
                        File.separator + "authentication.xlsx";
    }
}
