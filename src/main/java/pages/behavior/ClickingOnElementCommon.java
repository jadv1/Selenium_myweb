package pages.behavior;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.HelperMweb;

import java.util.HashMap;
import java.util.List;

import static pages.behavior.Consts.*;

public class ClickingOnElementCommon implements ClickingOnElementBehavior{

    WebDriver wd;
    TimeBehavior tb;
    FindBehavior fb;
    HoveringBehavior hb;

    public ClickingOnElementCommon(WebDriver driver){
        wd = driver;
        fb = new FindCommonBehavior(wd);
        tb = new TimeCommonBehavior(wd);
        hb = new HoveringCommonBehavior(wd);
    }
    @Override
    public void clickOnDropDownlist(String str) {

    }

    @Override
    public void clickOnItemByItemID(String id, String ID_itemModel) {
        on(fb.findElementByLocator(String.format(id_, ID_itemModel)+" "+String.format(tdTitle, id)+" a"));
    }

    @Override
    public void findAndClickFromDropDownList(HashMap<String, String> o) {
        List<WebElement> liwe = fb.findElementsByLocator(class_dropdown_);
        clickOnDropdownList(liwe, "li", o);
    }

    @Override
    public void clickOnRadioButton(String str) {

    }

    @Override
    public void clickOnCneckBox(String str) {

    }

    @Override
    public void onButton(String loc) {

    }

    @Override
    public void onNextWithSuffix() {
        fb.findElementByLocator(String.format(id_suffix, next_));
    }
    @Override
    public void onNext() {
        on(fb.findElementByLocator(String.format(id_, next)));
    }

    @Override
    public void onFinish() {
        on(fb.findElementByLocator(String.format(id_, finish)));
    }

    @Override
    public void clickOnRadioButton(List<WebElement> licontainer, String[] radiobtnsshifted) {

    }

    @Override
    public void clickOnRadioButtons(List<WebElement> licontainer, String[] radiobtnsshifted) {

    }

    @Override
    public void clickOnOpen() {

    }

    @Override
    public void on(WebElement we) {
        we.click();
    }


    @Override
    public void on(List<WebElement> liwe, HashMap<String, String> o) {
        searchingThroughListOfElementsByTxt(0, liwe, o);
    }

//    @Override
//    public void clickOnShowAll() {
//        on(fb.findElementByLocator("#"+ID_pagerLink));
//        tb.waitfor(sec5);
//    }

    @Override
    public void clickOnItemCheckBoxByItemId(String id, String ID_itemModel) {
        String strloc = String.format(id_, ID_itemModel)+" "+"tr.jqgrow";
        List<WebElement> liwetr = fb.findElementsByLocator(strloc);
        for (WebElement we: liwetr) {
            if(fb.findElementByElementAndLocator(we, String.format(tdTitle_prefix, id.substring(0,2))+" a").getText().equals(id)){
                hb.scrollDownToElementCenterVertical(fb.findElementByElementAndLocator(we, "input"));
                on(fb.findElementByElementAndLocator(we, "input"));
                break;
            }
        }
    }

    private void searchingThroughListOfElementsByTxt(int i, List<WebElement> liwe, HashMap<String, String> o) {
        if(i<liwe.size() && liwe.get(i).getText().equals(o.get(koption))){
            tb.waitfor(sec3);
            liwe.get(i).click();
        }
        else{
            searchingThroughListOfElementsByTxt(++i, liwe, o);
        }
    }

    @Override
    public void clickOK() {

    }

    @Override
    public void clickOoubleOn(WebElement we) {

    }

    @Override
    public void clickOncneckBox(List<WebElement> liwe, String[] arrcnecks) {

    }

    @Override
    public void clickCneckBoxOn() {

    }

    @Override
    public void clickCneckBoxOff() {

    }

    @Override
    public void clickOnDropdownListItemDivContaining(List<WebElement> liwe, String str) {
        for (WebElement we : liwe){
            if(fb.findElementBy(we, By.cssSelector("div")).getAttribute("innerHTML").toLowerCase().contains(str.toLowerCase())) {
                fb.findElementBy(we, By.cssSelector("div")).click();
                break;
            }
        }
    }

    @Override
    public void clickOnDropdownList(List<WebElement> liwe, String cssloc, HashMap<String, String> o) {
        int i=0;
        do{
            try {
                for (WebElement we : liwe){
                    List<WebElement> lili = fb.findElementsByElementAndLocator(we, cssloc);

                    for (WebElement weli: lili) {

//                        System.out.println("============================== Next step case ==============================");
//                        System.out.println(weli.getAttribute("title"));
//                        System.out.println(o.get(kmenuListItem));
//                        System.out.println("============================== Next step case ==============================");
                        if(weli.getAttribute("title").equals(o.get(kmenuListItem))){
                            we.click();
                            HelperMweb hc = new HelperMweb();
                            hc.setMethodName(o.get(kMethodName));
                            hc.setEdgedriver(wd);
                            tb.waitfor(sec5);
                            (new HoveringCommonBehavior(wd)).moveTo(weli);
                            hc.takeScreenShot();
                            weli.click();
                            break;
                        }

                    }
                }
            } catch(StaleElementReferenceException e) {
                i++;
                tb.waitfor(sec5);
                System.out.println("i = "+ i);
            }
        }while (i>0 && i<5);
    }
}
