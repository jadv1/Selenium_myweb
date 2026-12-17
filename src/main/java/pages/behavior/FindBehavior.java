package pages.behavior;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public interface FindBehavior {
    WebElement findElementBy(WebElement we, By by);
    WebElement findElementByLocator(String csslocator);
    List<WebElement> findElementsByLocator(String csslocator);

    WebElement findElementByElementAndLocator(WebElement we, String csslocator);
    List<WebElement> findElementsByElementAndLocator(WebElement we, String csslocator);

    WebElement findElementByLocatorId(String idLoc);

    WebElement findElementByName(List<WebElement> elementsByLocator, String s);

    List<WebElement> findElementsByLocatorIDdropdownList(String loc);
}
