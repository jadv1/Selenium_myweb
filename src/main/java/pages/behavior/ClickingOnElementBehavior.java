package pages.behavior;

import org.openqa.selenium.WebElement;

import java.util.HashMap;
import java.util.List;

public interface ClickingOnElementBehavior {
    void clickOnDropDownlist(String str);
    void clickOnItemByItemID(String str, String ID_itemModel);
    void findAndClickFromDropDownList(HashMap<String, String> o) ;
    void clickOnRadioButton(String str);
    void clickOnCneckBox (String str);
    void onButton(String loc);
    void onNextWithSuffix();

    void onNext();

    void onFinish();

    void clickOnRadioButton (List <WebElement> licontainer , String [] radiobtnsshifted) ;
    void clickOnRadioButtons (List <WebElement> licontainer , String [] radiobtnsshifted) ;
    void clickOnOpen () ;
    void on(WebElement we) ;
    void clickOK();
    void clickOoubleOn(WebElement we) ;
    void clickOncneckBox(List<WebElement> liwe, String[] arrcnecks) ;
    void clickCneckBoxOn() ;
    void clickCneckBoxOff() ;
    void clickOnDropdownListItemDivContaining(List <WebElement> liwe, String tabName) ;
    void clickOnDropdownList(List <WebElement> liwe, String elem, HashMap<String, String> o) ;

    void on(List<WebElement> liwe, HashMap<String, String> o);

//    void clickOnShowAll();

    void clickOnItemCheckBoxByItemId(String id, String ID_itemModel);
}
