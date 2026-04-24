package Class67_to_71_TestNGClass1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.*;


public class BaseTest {

    WebDriver driver;

    public BaseTest(){
        PageFactory.initElements(driver,this);
    }

    //String browser = "Chrome";

//    @Parameters("browser")
    @BeforeMethod
    public void setUp() {
        String browser = "chrome";

        if (browser.equalsIgnoreCase("Chrome")) {
//            driver = new ChromeDriver();
        } else {
//            driver = new FirefoxDriver();
        }

//        System.out.println("Opening " + browser);
            System.out.println("0Opening the Website");


        }

        @AfterMethod
        public void cleanUp () {
//        driver.quit();
            System.out.println("9Closing the Website");
        }
    }
