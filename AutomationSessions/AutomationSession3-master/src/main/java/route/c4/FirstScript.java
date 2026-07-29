package route.c4;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstScript {
    WebDriver driver = new ChromeDriver();
    public void navigateTo()
    {
       //navigate to amazon
       driver.get("https://www.amazon.eg/-/en/");
       // driver.navigate().to("https://www.amazon.eg/-/en/");

        //get title
        System.out.println(driver.getTitle());  // هتجيب ال title اللي قى ال dom هلاقيه فى ال console

        //mange size
        //driver.manage().window().maximize();
        driver.manage().window().setSize(new Dimension(1000,500));



        //close
       // driver.close();

        // quit
        //driver.quit();
    }
}
