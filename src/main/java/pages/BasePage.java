package pages;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.LoadableComponent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.behavior.*;

import java.util.HashMap;

import static pages.behavior.Consts.*;
import static org.junit.Assert.fail;

public abstract class BasePage extends LoadableComponent<BasePage> {
    protected static final Logger log = LoggerFactory.getLogger(BasePage.class);
    protected WebDriver driver;
    protected HelperMweb hc;
    protected ClickingOnElementBehavior clck_b;
    protected TimeBehavior tb;
    protected FindBehavior fb;
    protected ScrollingBehavior sb;
//    protected TypingBehavior tpb;
//    protected FillUpBehavior fillup_b;
//    protected HoveringBehavior hb;

    private void clickOnButton(String elemBtn , String elemID) {
        clck_b.on(fb.findElementByLocator(String.format(elemBtn , elemID)));
    }

    public void setHelper(HelperMweb hc) {
        this.hc = hc;
    }
    public void setFb(FindBehavior fb) { this.fb = fb;}
    public void setClck_b(ClickingOnElementBehavior clck_b) { this .clck_b = clck_b; }
    public void setTb (TimeBehavior tb) { this.tb = tb ; }
    public WebDriver getDriver() { return driver ; }

    public void clickOnOk () {
        hc.takeScreenShot() ;
        clck_b.clickOK() ;
    }
    public void clickOnCancel() {
        hc.takeScreenShot();
        clck_b.onButton(String.format(inputValue, cancel));
    }
    public void clickOnNext () {
        hc.takeScreenShot();
        clck_b.onNext();
        tb.waitfor(sec3);
    }
//    void verifyModalMessage (String msg) { vb.verifyModal(msg) ; }
//    void clickOnButtonModalOk () {
//        hs.takeScreenShot() ;
//        clck_b .clickOnButton(String .format( modal_+inputValue, DK) ) ;
//        clck_b.clickOnButton(cs_modal_btn_ok);
//    }
//    void clickOnButtonModalYes () {
//        hs.takeScreenShot() ;
//        clck_b.clickOnButton(String.format( cs_modal_btn_YesarNo, y)) ;
//    }

//    void clickOnButtonModalNo() {
//        hs.takeScreenShot();
//        clcK_b.clickOnButton(String.format(cs_modal_btn_YesOrNo, n));
//    }
// ======================================= Lear =============-=~=========================
//    protected void clickOnCheckBoxifSelected (String chckElem, String elemid) {
//        if(! fb .findElementByLocator(String.format(chckElem , elemid )) .isSelected()){
//            clck_b .clickOnCheckBox(String.format(chckElem , elemld) ) ;
//        }
//    }
    public void next (String elem , String btnName) { clickOnButton(elem , btnName) ; }

    public void fillForm(HashMap<String, String> o){
    };


//    public void saveAndContinue () { clickOnButton(inputName , btnSvCnt) ; }
//    public void saveAndFinish() { clickOnButton( inputName , btnSvEnd) ; }
//    public void closeOocumentBasket(){
//        tb.waitUntilElementsisVisible( String.format( docbskt_bt_, buttonTag ) , sec5*sec3*sec2*sec5 );
//        fb.findElementsByLocator(String.format(docbskt_bt_ , buttonTog)).get(0).click() ;
//        fb.waitfor(sec5) ;
//    }

//    public void callUseCaseJob (UseCaseFramePage uc) {
//        uc.setWd(dr1ver );
//        tb.waitUntilElementsEnable (By.id(id_ifrome)) ;
//        uc.enterUseCase( fb.findElementByLocator ("#"+ id_iframe ) ) ;
//    }
//    public void enterusecase(UseCaseFramePage uc){
//        callUseCaseJob( uc) ;
//    }

    public void selectItemsByPosDo(HashMap<String, String> o) {
        hc.setFb(new FindCommonBehavior(driver));
        hc.setTb(new TimeCommonBehavior(driver));
        hc.selectItemsByPos(o);
//
//        String[] arrpos = o.get(kpos).split(",");
//        List<WebElement> liwe = fb.findElementsByLocator("[id=\"alertsModel\"] tr[tabindex=\"-1\"]");
//        checkItemsByPosition(0, arrpos, liwe);
//        tb.waitfor(sec3);
    }


    public void clickOnMenubarListItem(HashMap<String, String> o) {
        clck_b.findAndClickFromDropDownList(o);
        tb.waitfor(sec5);
    }


    public void selectItemsByPos(HashMap<String, String> o) {
        selectItemsByPosDo(o);
    }

    public void clickOnDetailsAttachment(String id) {
        clickOnMenuFunctionByID(id);
    }
    public void selectMainMenuListElementById(String id) {
        clickOnMenuFunctionByID(id);
    }
    public void clickOnByID(String id) {
        clck_b.on(fb.findElementByLocatorId(id));
    }
    public void orderByCreateDate(String loc) {
        clck_b.on(fb.findElementByLocator(loc));

    }
    protected void navigateTo(WebElement tabDb, String loc) {
        clck_b.on(tabDb);
        tb.waitfor(sec5);
        clck_b.on(fb.findElementByLocator(loc));
    }
    public void clickOnMenuFunctionByID(String id) {
        clickOnByID(id);
    }

    public void saveChanges(String loc) {
        clck_b.on(fb.findElementByLocator(loc));
        tb.waitfor(sec5*sec2);
    }


    public void clickOnMenubarItem(String idItem) {
        clck_b.on(fb.findElementByLocatorId(idItem));
    }


    public void acceptModalPopUp() {
        Alert alert = getDriver().switchTo().alert();
        String amsg = alert.getText();
        log.info(amsg);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        alert.accept();
    }

    public void closeWindow(){
        getDriver().quit();
    }
}
