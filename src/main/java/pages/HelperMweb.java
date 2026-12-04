package pages;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.LoadableComponent;

import pages.behavior.FindBehavior;
import pages.behavior.TimeBehavior;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.TimeUnit;

import static pages.behavior.Consts.*;

public class HelperMweb extends LoadableComponent<HelperMweb> {
    WebDriver driver;
    WebDriver chrdriver;
    WebDriver eddriver;

    TimeBehavior tb;
    FindBehavior fb;
    private String urlload;
    private String pagetrim;
    private String browser;
    private String srvlttr;
    private String url;
    private final String edgeppdrive = "webdriver.edge.driver";
    LoginPage poLogin;
    private final String urlinit= urlmyweb;
    List<String> liregid;

    private String methodName;
    /**
     *
     */
    @Override
    protected void load() {
        driver.get(urlload);
    }

    /**
     * @throws Error
     */
    @Override
    protected void isLoaded() throws Error {
        Assert.assertTrue(driver.getCurrentUrl().contains(pagetrim));
    }

    public DatabasePage callDatabasePage(WebDriver brwDriver) {
        return PageFactory.initElements(brwDriver, DatabasePage.class);
    }

    public void tearDwnClass() {
        try {
            Runtime.getRuntime().exec("taskkill /F /IM chromedriver.exe");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setBrowser(String string) {
        browser = string.toLowerCase();
    }


    public void setMethodName(String methodName) {
        this.methodName = methodName;
    }
    public static void waitfor(int s) {
        try {
            TimeUnit.SECONDS.sleep(s);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void setEnv(HashMap<String, String> o, String srvLetter) {
        setUrl(urlmyweb);
        o.put("url", getUrl());
//        o.put("usr", getUsrname());
//        o.put("pwd", getUsrpwd());
        o.put("t", "1");
    }
    public void setFb(FindBehavior fb) {
        this.fb = fb;
    }

    public void setTb(TimeBehavior tb) {
        this.tb = tb;
    }


    private String getSrvLetter() {
        return srvlttr;
    }
    public void setUrl(String url) {
        this.url = url;
    }
    public String getUrl() {
        return url;
    }
    public void login(String brwsr, String usr, String pwd) {
//        setLoginname(usr);
//        setLoginpw(pwd);
        callLogginPage(brwsr, getUrl());
    }
    public void login(String wdurl) {


        if(getBrowser().equals("c")) {
            openMyWebWithChrome(wdurl);
//            loginWithChrome(wdurl);
        }
        else if(getBrowser().equals("f")) {
//            loginWithFf(wdurl);
        }
        else {
            openMyWebWithEdge(wdurl);
//            loginWithEdge(wdurl);
        }
    }

    private void loginWithEdge(String wdurl) {
        WebDriverManager.edgedriver().setup();
    }

    private void loginWithChrome(String wdurl) {
        openMyWebWithChrome(wdurl);
        setPoLogin(PageFactory.initElements(getChrdriver(), LoginPage.class));
        getPoLogin().login("getLoginname()", "getLoginpw()");
    }

    private void openMyWebWithChrome(String wdurl) {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        options.addArguments("window-position=1911,0");
        setChrdriver(new ChromeDriver(options));
        getChrdriver().get(wdurl);
//        waitLoadPage("www.jadv.site");
    }
    private void openMyWebWithEdge(String wdurl) {
        WebDriverManager.edgedriver().setup();
        EdgeOptions options = new EdgeOptions();
        options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
        options.setExperimentalOption("useAutomationExtension", false);
        options.addArguments("window-position=1911,0"); //Right Philips
//        options.addArguments("window-position=0,0"); //Middle HP
//        options.addArguments("window-position=-980,0");//Left Laptop
//        options.addArguments("start-maximized");//Ok, but position overrides it.
//        options.addArguments("--window-size=1939,1081");

//        options.addArguments("--disable-dev-shm-usage");
//        options.addArguments("--headless=new");
//        options.addArguments("--no-sandbox");
//        List<String> excludeSwitches = List.of("enable-automation");
//        List<String> args = Arrays.asList("window-position=1280,0", "window-size=1939,1081");
//        Map<String, Object> map = new HashMap<>();
//        map.put("excludeSwitches", excludeSwitches);
//        map.put("args", args);

//        options.setCapability("ms:edgeOptions", map);

        setEdgedriver(new EdgeDriver(options));

//        HelperMweb.waitfor(sec5);
//        HelperCS.waitfor(getExtraSegs());
        getEdgedriver().get(wdurl);
    }

    public WebDriver getEdgedriver() {
        return eddriver;
    }

    public void setEdgedriver(WebDriver driver) {
        eddriver = driver;
    }

    public boolean waitLoadPage(String str) {
        boolean pload = false;
        int counter = 3000; // We'll allow only 6000 execution max.

        ptln("pload in "+str+" = "+ pload + "\n");
        while (!pload && counter>0) {

            if(getBrwDriver().getCurrentUrl().contains(str)) {
                pload = true;
                ptln("pload in "+str+" = "+ pload + "\n\n");
//				ptln("pload = " + pload + "\n");
            }
            counter--;

        }
        return pload;
    }

    public WebDriver getBrwDriver() {
        return getChrdriver();
//        if(getBrowser().equals("c")) {
//            return getChrdriver();
//        }
//        else if(getBrowser().equals("f")) {
//            return getFfdriver();
//        }
//        else if(getBrowser().equals("e")) {
//            return getEdgedriver();
//        }
//        else  {
//            return getIedriver();
//        }
    }

    public WebDriver getChrdriver() {
        return chrdriver;
    }
    public String getBrowser() {
        return browser;
    }
    public void callLInitPage(String brws, String url) {
        setBrowser(brws); // (c = Chrome, f = FireFox, "" = IE)
        login(url);

    }
    public void callLogginPage(String brws, String url) {
        setBrowser(brws); // (c = Chrome, f = FireFox, "" = IE)
        login(url);
    }
    private String getEdgeppdrive() {
        return edgeppdrive;
    }

    public void openMyWeb(String brs) {
        HashMap<String, String> o = new HashMap<String, String>();
        setEnv(o, getSrvLetter());
        setBrowser(brs); // (c = Chrome, f = FireFox, "" = IE)
        login(url);

//        tb = new TimeCommonBehavior(getBrwDriver());
//        tb.waitfor(sec5);
    }
//    public void loginWithEdge(String wdurl) {
//        System.setProperty(getEdgeppdrive(), getEdgedir());
//
//        EdgeOptions options = new EdgeOptions();
//
//        List<String> excludeSwitches = Arrays.asList("enable-automation");
//
//        List<String> args = Arrays.asList("window-position=1280,0", "window-size=1939,1081");
//
//        Map<String, Object> map = new HashMap<>();
//        map.put("excludeSwitches", excludeSwitches);
//
//        map.put("args", args);
//
//        options.setCapability("ms:edgeOptions", map);
//
//        setEdgedriver(new EdgeDriver(options));
//        HelperCS.waitfor(sec5);
//        getEdgedriver().get(wdurl);
//
//        setPoLogin(PageFactory.initElements(getEdgedriver(), LoginPage.class));
//        getPoLogin().login(getLoginname(), getLoginpw());
    public void setChrdriver(WebDriver chrdriver) {
        this.chrdriver = chrdriver;
        this.chrdriver.manage().deleteAllCookies();
    }
    public void ptln(String str) {
        System.out.print(str);
    }

    public LoginPage getPoLogin() {
        return poLogin;
    }
    public void setPoLogin(LoginPage poLogin) {
        this.poLogin = poLogin;
        this.poLogin.setHelper(this);
    }

    public String getUrlInit() {
        return urlinit;
    }

    public String getMethodName() {
        return methodName;
    }
    private BufferedImage cropImage(File filePath, int x, int y, int w, int h) throws IOException {
        BufferedImage originalImage = ImageIO.read(filePath);

        return originalImage.getSubimage(x, y, w, h);
    }

    public void takeScreenShot() {
        takeScreenShot(0,0, false);
    }

    public void takeScreenShot(int w, int h, boolean crop){

        File srcFile = ((TakesScreenshot) getBrwDriver()).getScreenshotAs(OutputType.FILE);
        File destFile = new File(String.valueOf(Paths.get("src","main","resources","cap", LocalDateTime.now().
                format(DateTimeFormatter.ofPattern("HHmmss_SS"))+"_"+getMethodName()+"_"+srcFile.getName().substring(10))));

        FileInputStream fInputS = null;
        FileOutputStream foutputS = null;

        manipulatingFiles(fInputS, srcFile, foutputS, destFile);

        if(crop && w!=0 && h!=0){
            // Case wanting to crop the image given width and height.
            try{
                ImageIO.write(cropImage(destFile, 0, 0, w, h), "png", destFile);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }


    }

    private static void manipulatingFiles(FileInputStream fInputS, File srcFile, FileOutputStream foutputS, File destFile) {
        try{
            fInputS = new FileInputStream(srcFile.getAbsolutePath());
            foutputS = new FileOutputStream(destFile);

            int buffersize;
            byte[] buffer = new byte[512];

            while ((buffersize= fInputS.read(buffer))>0){
                foutputS.write(buffer, 0, buffersize);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        finally {
            try {
                fInputS.close();
                foutputS.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void selectItemsByPos(HashMap<String, String> o) {
        liregid = new ArrayList<String>();
        String[] arrpos = o.get(kpos).split(",");
        List<WebElement> liwe = fb.findElementsByLocator(o.get(kIdCssSelector)+String.format(trTabindex, "-1"));
        checkItemsCheckboxByPosition(0, arrpos, liwe, liregid);
        tb.waitfor(sec3);
    }
    public void checkItemsCheckboxByPosition(int i, String[] arrpos, List<WebElement> liwe, List<String> liregid) {
        if(i<arrpos.length){
            String loc = "td span a"+String.format(not, String.format(id_prefix, relatedAttachmentsLink_));

            try{
                //Saving the number into the list of ids
                String idnumber = fb.findElementBy(liwe.get(Integer.parseInt(arrpos[i])), By.cssSelector(loc)).getText();
                System.out.println(idnumber);
                liregid.add(idnumber);
            }catch (org.openqa.selenium.NoSuchElementException e){
                System.err.println("Jadv: "+"It might not be any url to click on!");
                System.err.println(e.getMessage());
            }

            //Clicking on the checkbox
            fb.findElementBy(liwe.get(Integer.parseInt(arrpos[i])), By.cssSelector("td")).click();
            checkItemsCheckboxByPosition(++i, arrpos, liwe, liregid);
        }
    }

}
