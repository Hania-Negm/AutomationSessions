package login;

import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.SecurePage;

public class LoginTest {
    private HomePage HomePage;
    private LoginPage loginpage;
    private SecurePage securePage;

    private WebDriver driver;


@Test
    public void LoginForm() {
        driver=new ChromeDriver();
        loginpage = new LoginPage(driver);     //هناخد instance منها عشان اقدر استخدم ال methods اللي جواها
        HomePage = new HomePage(driver);//نفس الكلام
        securePage=new SecurePage(driver);

        //methods
        driver.get("https://the-internet.herokuapp.com/ ");
        HomePage.ClickLoginLink();
        loginpage.loginPage("tomsmith","SuperSecretPassword!");
        loginpage.ClickLoginButton();
        securePage.assertOnTextBox();

        //method chain
        loginpage.loginPage("tomsmith","SuperSecretPassword!").ClickLoginButton();



    }
}
