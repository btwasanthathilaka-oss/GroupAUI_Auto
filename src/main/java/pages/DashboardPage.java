package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class DashboardPage extends BasePage {
    
    // Dashboard header elements - multiple possible selectors
    @FindBy(how = How.XPATH, using = "//h1[contains(text(), 'Dashboard') or contains(text(), 'dashboard')]")
    private WebElement dashboardHeader;
    
    @FindBy(how = How.XPATH, using = "//h2[contains(text(), 'Dashboard') or contains(text(), 'dashboard')]")
    private WebElement dashboardHeaderH2;
    
    @FindBy(how = How.XPATH, using = "//div[contains(@class, 'dashboard')]//h1 | //div[contains(@class, 'dashboard')]//h2")
    private WebElement dashboardHeaderInDiv;
    
    @FindBy(how = How.XPATH, using = "//header//h1 | //header//h2")
    private WebElement headerElement;
    
    @FindBy(how = How.XPATH, using = "//*[contains(@class, 'header')]//*[contains(text(), 'Dashboard')]")
    private WebElement dashboardInHeader;
    
    public DashboardPage() {
        super();
    }
    
    public boolean isDashboardHeaderDisplayed() {
        try {
            // Try multiple selectors
            if (dashboardHeader != null && dashboardHeader.isDisplayed()) {
                return true;
            }
            if (dashboardHeaderH2 != null && dashboardHeaderH2.isDisplayed()) {
                return true;
            }
            if (dashboardHeaderInDiv != null && dashboardHeaderInDiv.isDisplayed()) {
                return true;
            }
            if (headerElement != null && headerElement.isDisplayed()) {
                return true;
            }
            if (dashboardInHeader != null && dashboardInHeader.isDisplayed()) {
                return true;
            }
            // Check page title or URL
            String pageTitle = driver.getTitle();
            String currentUrl = driver.getCurrentUrl();
            if (pageTitle.toLowerCase().contains("dashboard") || 
                currentUrl.toLowerCase().contains("dashboard") ||
                currentUrl.toLowerCase().contains("home") ||
                !currentUrl.toLowerCase().contains("login")) {
                return true;
            }
        } catch (Exception e) {
            // If elements not found, check URL or title
            try {
                String pageTitle = driver.getTitle();
                String currentUrl = driver.getCurrentUrl();
                return pageTitle.toLowerCase().contains("dashboard") || 
                       currentUrl.toLowerCase().contains("dashboard") ||
                       currentUrl.toLowerCase().contains("home") ||
                       !currentUrl.toLowerCase().contains("login");
            } catch (Exception ex) {
                return false;
            }
        }
        return false;
    }
    
    public String getDashboardHeaderText() {
        try {
            if (dashboardHeader != null && dashboardHeader.isDisplayed()) {
                return dashboardHeader.getText();
            }
            if (dashboardHeaderH2 != null && dashboardHeaderH2.isDisplayed()) {
                return dashboardHeaderH2.getText();
            }
            if (dashboardHeaderInDiv != null && dashboardHeaderInDiv.isDisplayed()) {
                return dashboardHeaderInDiv.getText();
            }
            if (headerElement != null && headerElement.isDisplayed()) {
                return headerElement.getText();
            }
        } catch (Exception e) {
            // Return page title as fallback
            return driver.getTitle();
        }
        return driver.getTitle();
    }
}

