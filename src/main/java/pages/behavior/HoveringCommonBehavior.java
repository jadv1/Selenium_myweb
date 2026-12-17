package pages.behavior;
import static pages.behavior.Consts.*;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;


public class HoveringCommonBehavior implements HoveringBehavior{

    private WebDriver wd;
    public HoveringCommonBehavior(WebDriver driver){
        wd = driver;
    }
    @Override
    public void moveTo(WebElement we) {
        Actions builder = new Actions(wd);
        builder.moveToElement(we).pause(sec3).perform();
    }
    @Override
    public void scrollDownToElementCenterVertical(WebElement we) {
        scrollDownToElement(we, "center"); //Same as start
//        scrollDownToElement(we, "start");

//        scrollDownToElement(we, "nearest");//Same as end
//        scrollDownToElement(we, "end");
    }
    @Override
    public void scrollDownToElement(WebElement we, String block) {

        JavascriptExecutor js = (JavascriptExecutor) wd;
        js.executeScript("arguments[0].scrollIntoView({ behavior: \"smooth\", block: \""+block+"\", inline: \"end\" });", we);
    }

}
