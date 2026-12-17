package pages.behavior;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ScrollingCommonBehavior implements ScrollingBehavior{
    private WebDriver wd;
    public ScrollingCommonBehavior(WebDriver driver){
        wd = driver;
    }
    /**
     * @param we
     */
    @Override
    public void scrollDownToElementCenterVertical(WebElement we) {
        scrollDownToElement(we, "center");
    }

    /**
     * @param we
     * @param block
     */
    @Override
    public void scrollDownToElement(WebElement we, String block) {
        JavascriptExecutor js = (JavascriptExecutor) wd;
        js.executeScript("arguments[0].scrollIntoView({ behavior: \"smooth\", block: \""+block+"\", inline: \"end\" });", we);
    }
}
