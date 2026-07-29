package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class DropdownPage {
    private WebDriver driver; // driver

    public DropdownPage(WebDriver driver) {  // constructor
        this.driver = driver;
    }

    // locator
    private By Dropdown = By.id("dropdown");

    //methods
    public void SelectFromDropDown (String option)
    {
     FindDropDownElement().selectByVisibleText(option);
    }
    public List<String> getDropDownList() {
        //click on dropdown and try to select option
        List<WebElement> optionInDropDown = FindDropDownElement().getAllSelectedOptions();

        //store values that exist in dropdown
        List<String> optionText = new ArrayList<>();
        for (WebElement option : optionInDropDown) {
            optionText.add(option.getText());
        }
        return optionText;

    }


    private Select FindDropDownElement ()
    {
        return new Select(driver.findElement(Dropdown));//  هنا انا واخد control على ال dropdown كلها
    }
}
