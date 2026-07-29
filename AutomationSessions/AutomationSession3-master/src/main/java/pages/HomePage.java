package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver; // global field

    public HomePage(WebDriver driver) {   // constructor
        this.driver = driver;
    }

    // locators
    private By loginlink = By.linkText("Form Authentication"); // create locator
     private By dropdownLink= By.linkText("Dropdown");

    //method
    public void ClickLoginLink () //
    {
       driver.findElement(loginlink).click();  // كده هروح اجيب ال locator و interact معاه هعمل click عليه ف بكده هيعمل navigation لل login page
    }

    public void ClickDropDownLink(){
        driver.findElement(dropdownLink).click();
    }
    public void ClickLogin(){
        ClickLink("Form Authentication");
    }
    public void ClickDropDown(){
        ClickLink("Dropdown");
    }
    public void ClickFrameLink()
    {
        ClickLink("Frames");
    }
    public void ClickDLoadingLink(){
        ClickLink("Dynamic Loading");
    }
    public void ClickLink (String linkText){    // كده انا عملت method dynamic ومش هحتاج كل شويه اعمل locator
        driver.findElement(By.linkText(linkText)).click();

    }
}
