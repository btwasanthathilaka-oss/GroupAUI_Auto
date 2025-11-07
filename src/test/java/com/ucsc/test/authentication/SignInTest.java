package com.ucsc.test.authentication;

import modals.Login;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

public class SignInTest extends AuthenticationBaseTest{

    @Test(description = "TC-001", dataProvider = "commonDataProvider")
    public void verifyLoginWithValidAndInvalidCredentials(Login login){
        // Create LoginPage instance using Page Factory
        LoginPage loginPage = new LoginPage();
        
        // Verify login page is displayed
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page is not displayed");
        
        // Perform login using Page Factory methods
        loginPage.login(login.getUsername(), login.getPassword());
        
        // Wait for page to load
        try {
            Thread.sleep(3000); // Wait for page to load after login attempt
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        // Check test type and validate accordingly
        String testType = login.getTestType() != null ? login.getTestType().toLowerCase() : "";
        
        if ("valid".equals(testType)) {
            // For valid credentials, verify dashboard header is displayed
            DashboardPage dashboardPage = new DashboardPage();
            boolean isDashboardDisplayed = dashboardPage.isDashboardHeaderDisplayed();
            
            Assert.assertTrue(isDashboardDisplayed, 
                "Dashboard header should be displayed after valid login for: " + login.getUsername());
            
            String headerText = dashboardPage.getDashboardHeaderText();
            System.out.println("✓ Valid login successful for: " + login.getUsername());
            System.out.println("  Dashboard header found: " + headerText);
            System.out.println("  Current URL: " + dashboardPage.getCurrentUrl());
            
        } else if ("invalid".equals(testType)) {
            // For invalid credentials, verify user is still on login page or error is shown
            boolean isStillOnLoginPage = loginPage.isLoginPageDisplayed();
            String currentUrl = loginPage.getCurrentUrl();
            
            // User should remain on login page or see error message
            Assert.assertTrue(isStillOnLoginPage || currentUrl.contains("login"), 
                "User should remain on login page after invalid login attempt. Username: " + 
                (login.getUsername().isEmpty() ? "(empty)" : login.getUsername()));
            
            System.out.println("✗ Invalid login test - Login failed as expected");
            System.out.println("  Username: " + (login.getUsername().isEmpty() ? "(empty)" : login.getUsername()));
            System.out.println("  Password: " + (login.getPassword().isEmpty() ? "(empty)" : "***"));
            System.out.println("  Current URL: " + currentUrl);
            
        } else {
            // If testType is not specified, try to determine based on URL
            String currentUrl = loginPage.getCurrentUrl();
            if (currentUrl.contains("dashboard") || currentUrl.contains("home")) {
                DashboardPage dashboardPage = new DashboardPage();
                Assert.assertTrue(dashboardPage.isDashboardHeaderDisplayed(), 
                    "Dashboard header should be displayed after login");
                System.out.println("✓ Login successful for: " + login.getUsername());
            } else {
                System.out.println("Login attempted for: " + login.getUsername());
            }
        }
    }
}
