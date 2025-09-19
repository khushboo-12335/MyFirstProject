package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage {
         WebDriver driver;

        @FindBy(name = "username")
        WebElement usernameField;

        @FindBy(name = "password")
        WebElement passwordField;

        @FindBy(xpath  = "//div[@class='orangehrm-login-form']/form/div[3]/button")
        WebElement loginButton;
        
        @FindBy(xpath  = "//div[@class='orangehrm-login-error']/div[1]/div[1]/p")
        WebElement errorMsg;

        public LoginPage(WebDriver driver) {
            this.driver = driver;
            PageFactory.initElements(driver, this); // Initializes web elements
        }

        public void enterUsername(String username) {
            usernameField.sendKeys(username);
        }

        public void enterPassword(String password) {
            passwordField.sendKeys(password);
        }

        public void clickLogin() {
            loginButton.click();
            
        }
        public void verifyErrMsg(String expectedRes) {
        	   
            String actualRes = errorMsg.getText();
             
            // Verify Error Message
            Assert.assertEquals(actualRes,expectedRes);
      
        }
    }
