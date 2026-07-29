package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.NoSuchElementException;

public class ExDynamicLoadingPage {

    private WebDriver driver ;
    //private WebDriverWait wait;
    private FluentWait<WebDriver>wait;
    private String text ="Hello World!";

    public ExDynamicLoadingPage(WebDriver driver) {
        this.driver = driver;

        //implicit wait
       // driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));  //poll 0.5s

        //Explicit wait   poll 0.5
        //wait=new WebDriverWait(driver, Duration.ofSeconds(5));

        wait=new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(5))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class)
                .withMessage("Element not found");


    }
    //locators
    private By startButton =By.xpath("//div//button");
    private By finishText =By.id("finish");
    private By loadingBar =By.id("loading");

    public ExDynamicLoadingPage ClickStartButton()
    {
       // wait.until(ExpectedConditions.elementToBeClickable(startButton));  // explicit wait
        driver.findElement(startButton).click();



       // wait.until(ExpectedConditions.invisibilityOfElementLocated(loadingBar));

        return this;

    }
    public ExDynamicLoadingPage assertOnFinishText()
    {
        wait.until(ExpectedConditions.visibilityOfElementLocated(finishText));
        Assert.assertEquals(driver.findElement(finishText).getText(),text,"Finish text is incorrect");
        return this;
    }



}
