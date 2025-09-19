package stepDefinitions;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.HomePage;
import pages.LoginPage;
import io.cucumber.java.en.Then;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
public class LoginSteps {
	 WebDriver driver;
	 LoginPage loginPage;
     HomePage homePage;
     @Given("User is on the login page")
     public void userIsOnTheLoginPage() {
         System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"\\src\\test\\resources\\chromedriver.exe"); // Set your chromedriver path
         driver = new ChromeDriver();
         driver.manage().window().maximize();
         driver.get("https://opensource-demo.orangehrmlive.com/");// Replace with your login page URL
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
         loginPage = new LoginPage(driver);
         homePage = new HomePage(driver);
     }

     @When("User enters {string} and {string}")
     public void userEntersCredentials(String username, String password) throws Exception {
        loginPage.enterUsername(username);
    	 Thread.sleep(1000);
    	 loginPage.enterPassword(password); 
     }

     @When("Clicks on the Login button")
     public void clicksOnTheLoginButton() throws Exception{
    	 Thread.sleep(1000);
         loginPage.clickLogin();

     }

     @Then("User should be redirected to the dashboard")
     public void userShouldBeRedirectedToTheDashboard() throws Exception {
         homePage.checkDashboard();
         }
     @Then("User should be able to see error message {string}")
     public void verifyErrorMessage(String expectedErrorMessage) {
   
         loginPage.verifyErrMsg(expectedErrorMessage);
   
     }
     @And("Close browser")
     public void teardown() {
    	  
         driver.quit();
     }

}