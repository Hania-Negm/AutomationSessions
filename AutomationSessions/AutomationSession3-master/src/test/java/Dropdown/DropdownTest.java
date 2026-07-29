package Dropdown;

import Base.Base;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DropdownPage;


import static org.testng.Assert.assertTrue;

import static org.testng.Assert.assertEquals;

public class DropdownTest extends Base {

    private DropdownPage dropdownPage;
    private String option ="Option 1";

    @BeforeMethod
    public void beforeMethod()
    {
        dropdownPage = new DropdownPage(driver);
    }

    @Test
    public void selectDropdown()
    {
        homePage.ClickDropDown();
        dropdownPage.SelectFromDropDown(option);

        var selectedOption = dropdownPage.getDropDownList();
        assertEquals(selectedOption.size(),1,"the size is incorrect");
        assertTrue(selectedOption.contains(option),"the option is incorrect");
    }
}
