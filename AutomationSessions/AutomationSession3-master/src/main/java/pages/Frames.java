package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Frames {
    private WebDriver driver;

    public Frames(WebDriver driver) {
        this.driver = driver;
    }

    //locators
    private By nestedFrameLink = By.linkText("Nested Frames");
    private By iFrame = By.linkText("iFrame");


    // METHODS
    public Frames clickNestedFrames()
    {
       driver.findElement(nestedFrameLink).click();
       return this;
    }

}
