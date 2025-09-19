package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class HomePage {
	WebDriver driver;

    @FindBy(xpath = "//h6[contains(text(),Dashboard)]")
    WebElement dashBoard;
    public HomePage (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); // Initializes web elements
    }

public void checkDashboard() throws Exception
{
	 String homePageHeading = dashBoard.getText();
     //Verify new page - HomePage
      Assert.assertEquals(homePageHeading,"Dashboard");
      Thread.sleep(3000);
}
}