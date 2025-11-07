package com.ucsc.test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import utils.DriverManager;

public class WebDriverBaseTest extends BaseTest {
    
    protected String baseUrl = "http://31.220.75.248";
    
    @BeforeMethod(alwaysRun = true)
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser) {
        if (browser == null || browser.isEmpty()) {
            browser = "chrome"; // Default browser
        }
        DriverManager.initializeDriver(browser);
        DriverManager.getDriver().get(baseUrl);
    }
    
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}

