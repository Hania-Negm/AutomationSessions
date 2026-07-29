package DynamicLoading;

import Base.Base;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DynamicLoadingPage;
import pages.ExDynamicLoadingPage;
import pages.HomePage;

public class ExDynamicLoadingTest extends Base {
    DynamicLoadingPage dynamicLoadingPage;
    ExDynamicLoadingPage exDynamicLoadingPage;

    @BeforeMethod
    public void beforeMethod() {
        dynamicLoadingPage = new DynamicLoadingPage(driver);
        exDynamicLoadingPage=new ExDynamicLoadingPage(driver);

    }
    @Test
    public void dynamicLoadingPage() {
        homePage.ClickDLoadingLink();
        dynamicLoadingPage.assertOnPageContent().clickFirstEx();  // method chain
        exDynamicLoadingPage.ClickStartButton().assertOnFinishText();
    }
}