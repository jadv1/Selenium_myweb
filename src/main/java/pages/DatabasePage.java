package pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.behavior.ClickingOnElementCommon;
import pages.behavior.FindCommonBehavior;
import pages.behavior.TimeCommonBehavior;

import java.awt.desktop.SystemEventListener;

import static pages.behavior.Consts.*;

public class DatabasePage extends BasePage{
    private static final Logger log = LoggerFactory.getLogger(DatabasePage.class);
    private String urlload;
    private String pagetrim;

    String nav_ag = String.format(a+href, agreLink);

    @FindBy(css="[id$="+_tabDb+"]")
    WebElement tabDb;

    public DatabasePage(WebDriver wd){
        driver = wd;
        fb = new FindCommonBehavior(driver);
        clck_b = new ClickingOnElementCommon(driver);
        tb = new TimeCommonBehavior(driver);
    }


    /**
     *
     */
    @Override
    protected void load() {driver.get(urlload); }

    /**
     * @throws Error
     */
    @Override
    protected void isLoaded() throws Error {
        Assert.assertTrue(driver.getCurrentUrl().contains(pagetrim));
    }

    public void agreggationTitles(){
//        clck_b.on(fb.findElementByLocator(String.format(id_suffix, _tabts)));
//        tb.waitfor(sec5);
//        clck_b.on(fb.findElementByLocator(String.format(id_suffix, _tabDb)));
        clck_b.on(tabDb);
        tb.waitfor(sec5);
        clck_b.on(fb.findElementByLocator(nav_ag));
        Assert.assertEquals(fb.findElementByLocator("#"+ID_gridR+" "+h1).getText(), db_agr_ttl);
    }
}
