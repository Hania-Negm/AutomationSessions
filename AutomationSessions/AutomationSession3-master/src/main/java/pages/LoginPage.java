package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;  // driver

    public LoginPage(WebDriver driver) {   // constructor
        this.driver = driver;   }

        //locator  عندى هنا Two locator
        private By usename = By.id("username");
        private By password = By.id("password");
        private By loginButton = By.className("radius");

        //هعمل Methods هت interact مع ال elements دي

        //methods
        public LoginPage loginPage (String Username,String Pass) {
            driver.findElement(usename).sendKeys(Username);
            driver.findElement(password).sendKeys(Pass);

            return this;
        }
        public LoginPage ClickLoginButton (){
            driver.findElement(loginButton).click();
            return  this;
        }

    }

