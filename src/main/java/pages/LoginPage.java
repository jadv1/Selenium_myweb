package pages;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.LoadableComponent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginPage extends LoadableComponent<LoginPage> {
    protected static final Logger log = LoggerFactory.getLogger(LoginPage.class);
    WebDriver driver;
    @FindBy(id="j_username_1")
    WebElement userID;
    @FindBy(id="j_password") WebElement password;
    @FindBy(id="textButton_btnLogin") WebElement login;
    String str;
    private HelperMweb hp;
    private String pload;
//    @FindBy(className="barone") WebElement loginTitle;


    public LoginPage(WebDriver driver){
        this.driver = driver;
        hp = new HelperMweb();
        PageFactory.initElements(driver, this);
    }
    public void login(String user, String pass){
//        driver.manage().window().maximize();
////        log.info("userID not visible yet \n");
//        while(!userID.isDisplayed()) {;}
////        log.info("userID already visible \n");
//        userID.sendKeys(user);
//        HelperMweb.waitfor(1);
////    	password.clear();
//        password.sendKeys(pass);
//        HelperMweb.waitfor(3);
//
//        login.click();
//        HelperMweb.waitfor(5);
    }

    public void setStr(String str) {
        this.str = str;
    }
    public String getStr() {
        return str;
    }

    @Override
    protected void load() {
        HelperMweb hc = new  HelperMweb();
        driver.get(hc.getUrl());
    }
    @Override
    protected void isLoaded() throws Error {
        Assert.assertTrue(driver.getCurrentUrl().contains("13080"));
    }

    public void setUserID(WebElement userID) {
        this.userID = userID;
    }

    public void setPassword(WebElement password) {
        this.password = password;
    }

    public void setLoginRedmine(WebElement login) {
        this.login = login;
    }
    public void setHelper(HelperMweb hp) {
        this.hp = hp;
    }
    public void setPageload(String pl) {
        pload = pl;
    }
    public String getPload() {
        return pload;
    }
}
