package pages;

import org.junit.*;

import static pages.behavior.Consts.*;

public class MyWebTest {

    private HelperMweb hc;

    @Before
    public void setup() {
        hc = new HelperMweb();
        hc.callLInitPage("c", hc.getUrlInit());
        hc.getBrwDriver().manage().window().maximize();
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
    public void TestC_AgregationTitles(){
        DatabasePage db = hc.callDatabasePage(hc.getBrwDriver());
        Assert.assertEquals(db.agreggationTitles(), db_agr_ttl);

        db.closeWindow();
    }
    @Test
    public void TestC_AgregationParagraphs(){
        DatabasePage db = hc.callDatabasePage(hc.getBrwDriver());
        String[] paragrphs = {P_Groupby_1, P_Groupby_2, P_Having_1, P_Having_2};
        db.verifyAgregationParagraphs(paragrphs);

        db.closeWindow();
    }
    @Test
    public void TestC_DataManipuationParagraphs(){
        DatabasePage db = hc.callDatabasePage(hc.getBrwDriver());
        String[] paragrphs = {p_dm_1, p_dm_2, p_dm_3, p_dm_4, p_dm_5, p_dm_6, p_dm_7, p_dm_8, p_dm_9, p_dm_10, p_dm_11};
        db.verifyDataManiParagraphs(paragrphs);

        db.closeWindow();
    }
}
