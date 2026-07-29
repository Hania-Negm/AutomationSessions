package nestedFrame;

import Base.Base;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.Frames;
import pages.NestedFrames;

import static org.testng.Assert.assertEquals;

public class FrameTest extends Base {

    private Frames frames;
    private NestedFrames nestedFrames;

    @BeforeMethod
    public void beforeMethod()
    {
        frames=new Frames(driver);
        nestedFrames=new NestedFrames(driver);
    }

    @Test
    public void FrameTest()
    {
        homePage.ClickFrameLink();
        frames.clickNestedFrames();
        nestedFrames.getLeftFrameText();
        nestedFrames.getBottomFrame();

       // assertEquals(nestedFrames.getLeftFrameText(),"Left","you are not on the targeted correct frame")
    }
}
