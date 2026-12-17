package pages.behavior;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public interface TimeBehavior {
    void waitUntilElementisEnable(By by);
    void waitfor(long s);
    List<WebElement> waitUntilElementsAreEnable (String cssloc, int secs);
    void waitUntilElementsisVisible(String cssloc, int s);
    void waitUntilElementsisVisible(By by , int sec);
}
