package pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.behavior.*;

import java.util.List;

import static pages.behavior.Consts.*;

public class DatabasePage extends BasePage{
    private static final Logger log = LoggerFactory.getLogger(DatabasePage.class);
    private String urlload;
    private String pagetrim;
    private List<WebElement> li_we = null;

    String nav_ag = String.format(a+href, agreLink);
    String nav_dm = String.format(a+href, damaLink);

    @FindBy(css="[id$="+_tabDb+"]")
    WebElement tabDb;

    public DatabasePage(WebDriver wd){
        driver = wd;
        fb = new FindCommonBehavior(driver);
        clck_b = new ClickingOnElementCommon(driver);
        tb = new TimeCommonBehavior(driver);
        sb = new ScrollingCommonBehavior(driver);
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

    public String agreggationTitles(){
//        clck_b.on(fb.findElementByLocator(String.format(id_suffix, _tabts)));
//        tb.waitfor(sec5);
//        clck_b.on(fb.findElementByLocator(String.format(id_suffix, _tabDb)));
        navigateTo(tabDb, nav_ag);
        return fb.findElementByLocator("#"+ID_gridR+" "+h1).getText();
    }

    public void verifyAgregationParagraphs(String[] pArray){
        navigateTo(tabDb, nav_ag);
        li_we = fb.findElementsByLocator(p_agre);

        li_we.forEach( (aWe)->{
            sb.scrollDownToElementCenterVertical(aWe);
            aWe.click();
            tb.waitfor(sec5);
            Assert.assertEquals( pArray[li_we.indexOf(aWe)], aWe.getText());
//            System.out.println(aWe.getText());
//            System.out.println(li_we.indexOf(aWe));
        });

    }

    public void verifyDataManiParagraphs(String[] pArray) {
        navigateTo(tabDb, nav_dm);
        li_we = fb.findElementsByLocator(p_dama);

        for (WebElement aWe: li_we){
            sb.scrollDownToElementCenterVertical(aWe);
            aWe.click();
            tb.waitfor(sec5);
            Assert.assertEquals( pArray[li_we.indexOf(aWe)], aWe.getText());
        }
    }
}
