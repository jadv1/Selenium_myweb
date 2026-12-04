package pages;

import org.junit.AfterClass;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;

import org.testng.annotations.AfterTest;

public class MyWebTest {

    private HelperMweb hc;

    @Before
    public void setup() {
        hc = new HelperMweb();
    }

    @AfterClass
    public static void tearDownClass() {
        HelperMweb hc = new HelperMweb();
        hc.tearDwnClass();
    }

    @Test
    public void runTest() {
        hc.callLInitPage("c", hc.getUrlInit());
        hc.getChrdriver().manage().window().maximize();
//        hc.getEdgedriver().manage().window().maximize();
//        Covid19 cv = hc.callCovidPage(hc.getBrwDriver());
//
//        cv.initCovidPage(Consts.covidurl);
//        HelperMweb.waitfor(3);
////		cv.acceptAll();
//        cv.acceptAllAndSubmit();
    }

//    @BeforeTest
//    public void TestSetup(){
//        WebDriverManager.chromedriver().setup();
//        ChromeOptions options = new ChromeOptions();
//        options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));
//        options.setExperimentalOption("useAutomationExtension", false);
//        driver = new ChromeDriver(options);
//    }

//    @AfterTest
//    public void closeWindow(){
//        driver.close();
//    }

    @Test
    public void test_Case_AgregationTitles(){
        hc.callLInitPage("c", hc.getUrlInit());
        hc.getChrdriver().manage().window().maximize();

        DatabasePage db = hc.callDatabasePage(hc.getBrwDriver());
        db.agreggationTitles();
        db.closeWindow();
    }
}
