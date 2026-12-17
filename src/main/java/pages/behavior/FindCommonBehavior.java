package pages.behavior;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

import static pages.behavior.Consts.*;

public class FindCommonBehavior implements FindBehavior{

    WebDriver wd;

    public FindCommonBehavior(WebDriver driver){
        wd = driver;
    }
    @Override
    public WebElement findElementBy(WebElement we, By by) {
        return we.findElement(by);
    }

    @Override
    public WebElement findElementByLocator(String csslocator) {
        return wd.findElement(By.cssSelector(csslocator));
    }
    @Override
    public WebElement findElementByLocatorId(String idLoc) {
        return findElementByLocator("#"+idLoc);
    }

    @Override
    public WebElement findElementByName(List<WebElement> liwe, String s) {
        for (WebElement we: liwe) {
            if(we.getText().equals(s)){
                return we;
            }
        }
        return null;
    }

    @Override
    public List<WebElement> findElementsByLocatorIDdropdownList(String idloc) {
        return findElementsByLocator("#"+idloc+" "+option);
    }

    @Override
    public List<WebElement> findElementsByLocator(String csslocator) {
        return wd.findElements(By.cssSelector(csslocator));
    }

    @Override
    public WebElement findElementByElementAndLocator(WebElement we, String csslocator) {
        return we.findElement(By.cssSelector(csslocator));
    }
    @Override
    public List<WebElement> findElementsByElementAndLocator(WebElement we, String csslocator) {
        return we.findElements(By.cssSelector(csslocator));
    }
}
