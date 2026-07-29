import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class BaseTest {
    static void main(String[] args) {

        WebDriver driver = new ChromeDriver();  // عشان استخدم ال  SELENIUM cabibities هنده علي ال driver

        driver.get("https://the-internet.herokuapp.com/"); // navigate to website
        driver.manage().window().maximize();  // maximize window

        String title=driver.getTitle(); //عايز احيب ال  title و هخزنه في ال string title
        System.out.println("TITLE"+title);  // هنطبع ال title

        //find input link and click on it

       // By inputlink = By.cssSelector("a[href=\"/inputs\"]"); // by used to locate  element in dom
        //By inputlink = By.linkText("Inputs");    text  لو فيه عندي linltext بستحدم ال
       // driver.findElement(inputlink).click(); // عشان interact مع ال element اللي عملتله locate

        //find all links and print size
        List< WebElement> links= driver.findElements(By.tagName("a"));
       // for (WebElement link:links)
       // {
        //    link.getSize();
       // }
        //Another way
        System.out.println("Number of links"  +links.size());

    }
}


