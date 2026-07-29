package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import pages.HomePage;

public class Base {
    protected WebDriver driver;
    protected HomePage homePage;

    //methods
    @BeforeMethod
    public void setup()
    {
        driver=new ChromeDriver();
        homePage=new HomePage(driver);

        driver.get("https://the-internet.herokuapp.com/");
        driver.manage().window().maximize();
    }
}
