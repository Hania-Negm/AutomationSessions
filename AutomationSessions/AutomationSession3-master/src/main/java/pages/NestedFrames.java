package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NestedFrames {

    private WebDriver driver;
    private  String topFrame= "frame-top";
    private  String bottomFrame="frame-bottom";
    private  String leftFrame="frame-left";
    private  String rightFrame="frame-right";
    private  String middleFrame= "frame-middle" ;



    public NestedFrames(WebDriver driver) {
        this.driver = driver;
    }

    //locator
    private By body = By.tagName("body");

    //methods
public String getLeftFrameText ()
{
   driver.switchTo().frame(topFrame).switchTo().frame(leftFrame);
  String leftFrameText = driver.findElement(body).getText();

  //driver.switchTo().frame(topFrame);  //back
  //driver.switchTo().parentFrame();  //back to main frame
  driver.switchTo().defaultContent();  //back to main frame

    return leftFrameText;

}

public String getBottomFrame(){
    driver.switchTo().frame(bottomFrame);
    String BottomFrameText= driver.findElement(body).getText();

    driver.switchTo().parentFrame();
    return BottomFrameText;
}

}
