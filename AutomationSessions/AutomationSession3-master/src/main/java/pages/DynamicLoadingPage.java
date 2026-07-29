package pages;

import com.beust.jcommander.IStringConverter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class DynamicLoadingPage {
    private WebDriver driver;
    private String text ="Dynamically Loaded Page Elements";

    public DynamicLoadingPage(WebDriver driver) {
        this.driver = driver;
    }
     //locators
    private By firstEx= By.partialLinkText("Example 1");
    private By secondEx=By.partialLinkText("Example 2");
    private By content = By.xpath("//div//h3");
    //methods
    public DynamicLoadingPage clickFirstEx()
    {
        driver.findElement(firstEx).click();
        return this;
    }
    //assertions
    public DynamicLoadingPage assertOnPageContent() {
        Assert.assertEquals(driver.findElement(content).getText(),text,"page content is incorrect" );
        return this;
    }
}
