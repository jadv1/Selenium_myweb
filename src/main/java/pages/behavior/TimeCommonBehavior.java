package pages.behavior;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

public class TimeCommonBehavior implements TimeBehavior{

    WebDriver wd;
    private static final Logger log = LoggerFactory.getLogger(TimeCommonBehavior.class);
    public TimeCommonBehavior(WebDriver driver){
        wd = driver;
    }

    @Override
    public void waitUntilElementisEnable(By by) {
        boolean found = false;
        int counter = 5;
        while (!found && counter> 0 ) {
            try {
                if (wd.findElement(by).isEnabled() && wd.findElement(by).isDisplayed()) {
                    found = true;
                    counter = 0;
                }
            } catch (NoSuchElementException | NullPointerException e) {
                log.info("time inside catch = " + counter);
                waitfor(1);
            }
            counter--;
        }
    }

    @Override
    public void waitfor(long s) {
        try {
            TimeUnit.MILLISECONDS.sleep( s*300) ;
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<WebElement> waitUntilElementsAreEnable(String cssloc, int secs) {
        waitfor(1);

        int counter = 5;
        if (secs != 0) {
            counter = secs;
        }
        while (counter > 0) {
            try {

                return wd.findElements(By.cssSelector(cssloc));
            } catch (NoSuchElementException | NullPointerException e) {
                System.out.println(Consts.MSG_entering_cache + counter);
                waitfor(5);
            }
            counter--;
        }
        return null;
    }

    @Override
    public void waitUntilElementsisVisible(String csslocator, int sec) {
        WebDriverWait ww = new WebDriverWait(wd , Duration.ofSeconds(sec));
        ww.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(csslocator)));
    }

    @Override
    public void waitUntilElementsisVisible(By by, int sec) {
        WebDriverWait ww = new WebDriverWait(wd , Duration.ofSeconds(sec));
        ww.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    public static long secs(long s) {
        return s*3000l;
    }
}
