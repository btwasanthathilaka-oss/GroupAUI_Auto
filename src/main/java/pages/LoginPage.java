package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends BasePage {
    
    // Page Factory - Finding elements using @FindBy annotation
    @FindBy(how = How.ID, using = "email")
    private WebElement emailInput;
    
    @FindBy(how = How.ID, using = "password")
    private WebElement passwordInput;
    
    @FindBy(how = How.XPATH, using = "//button[contains(text(), 'Sign in') or contains(text(), 'Login') or contains(text(), 'Log in')]")
    private WebElement signInButton;
    
    @FindBy(how = How.XPATH, using = "//input[@type='email' or @name='email' or @id='email']")
    private WebElement emailField;
    
    @FindBy(how = How.XPATH, using = "//input[@type='password' or @name='password' or @id='password']")
    private WebElement passwordField;
    
    @FindBy(how = How.XPATH, using = "//button[@type='submit']")
    private WebElement submitButton;
    
    // Alternative finders if the above don't work
    @FindBy(how = How.NAME, using = "email")
    private WebElement emailByName;
    
    @FindBy(how = How.NAME, using = "password")
    private WebElement passwordByName;
    
    public LoginPage() {
        super();
    }
    
    public void enterEmail(String email) {
        try {
            if (emailInput != null) {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement emailElement = wait.until(ExpectedConditions.visibilityOf(emailInput));
                emailElement.clear();
                emailElement.sendKeys(email);
                return;
            }
        } catch (Exception e) {
            // Continue to next option
        }
        try {
            if (emailField != null) {
                emailField.clear();
                emailField.sendKeys(email);
                return;
            }
        } catch (Exception e2) {
            // Continue to next option
        }
        try {
            if (emailByName != null) {
                emailByName.clear();
                emailByName.sendKeys(email);
            }
        } catch (Exception e3) {
            throw new RuntimeException("Could not find email input field", e3);
        }
    }
    
    public void enterPassword(String password) {
        try {
            if (passwordInput != null) {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement passwordElement = wait.until(ExpectedConditions.visibilityOf(passwordInput));
                passwordElement.clear();
                passwordElement.sendKeys(password);
                return;
            }
        } catch (Exception e) {
            // Continue to next option
        }
        try {
            if (passwordField != null) {
                passwordField.clear();
                passwordField.sendKeys(password);
                return;
            }
        } catch (Exception e2) {
            // Continue to next option
        }
        try {
            if (passwordByName != null) {
                passwordByName.clear();
                passwordByName.sendKeys(password);
            }
        } catch (Exception e3) {
            throw new RuntimeException("Could not find password input field", e3);
        }
    }
    
    public void clickSignIn() {
        try {
            if (signInButton != null) {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement button = wait.until(ExpectedConditions.elementToBeClickable(signInButton));
                button.click();
                return;
            }
        } catch (Exception e) {
            // Continue to next option
        }
        try {
            if (submitButton != null) {
                submitButton.click();
                return;
            }
        } catch (Exception e2) {
            // Continue to next option
        }
        try {
            if (signInButton != null) {
                signInButton.click();
            }
        } catch (Exception e3) {
            throw new RuntimeException("Could not find sign in button", e3);
        }
    }
    
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickSignIn();
    }
    
    public boolean isLoginPageDisplayed() {
        try {
            return emailInput.isDisplayed() || emailField.isDisplayed() || emailByName.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}

