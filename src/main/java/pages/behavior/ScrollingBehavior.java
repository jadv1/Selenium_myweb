package pages.behavior;

import org.openqa.selenium.WebElement;

public interface ScrollingBehavior {
    void scrollDownToElementCenterVertical(WebElement we);

    void scrollDownToElement(WebElement we, String block);
}
