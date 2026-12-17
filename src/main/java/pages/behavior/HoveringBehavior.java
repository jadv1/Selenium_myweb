package pages.behavior;

import org.openqa.selenium.WebElement;

public interface HoveringBehavior {
    void moveTo(WebElement we) ;

    void scrollDownToElementCenterVertical(WebElement we);

    void scrollDownToElement(WebElement we, String block);
}
