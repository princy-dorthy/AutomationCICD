package base;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pageobjects.LoginPage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class TestBase {

    public WebDriver driver;
    public LoginPage loginPage;

    public WebDriver initializeDriver() throws IOException {
        Properties properties = new Properties();
        FileInputStream fis = new FileInputStream(
                System.getProperty("user.dir") + "/src/main/java/resources/GlobalSettings.properties"
        );
        properties.load(fis);
//        String browserName = properties.getProperty("browser");

        String browserName = System.getProperty("browser")!=null ? System.getProperty("browser")
                : properties.getProperty("browser");

        if (browserName.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }

        else if (browserName.equalsIgnoreCase("chromeheadless")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            driver = new ChromeDriver(options);
        }

//        if (browserName.contains("chrome")) {
//            ChromeOptions options = new ChromeOptions();
//            if(browserName.contains("headless")){
//                options.addArguments("headless");
//            }
//            driver = new ChromeDriver(options);
//            driver.manage().window().setSize(new Dimension(1440,900));
//        }

        else if (browserName.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        return driver;
    }

    @BeforeMethod(alwaysRun = true)
    public LoginPage launchApplication() throws IOException {
        driver = initializeDriver();
        loginPage = new LoginPage(driver);
        loginPage.openUrl();
        return loginPage;
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.close();
        }
    }

    public List<HashMap<String,String>> getJsonDataToMap(String jsonpath) throws IOException {
        String jsonContent = FileUtils.readFileToString(new File(jsonpath));

        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String,String>> data =mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
        });
        return data;
    }

    public String getScreenShot(String testName,WebDriver driver) throws IOException {
        String absolutePath = System.getProperty("user.dir") + "//reports//" +testName + ".png";
        File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        File destination = new File(absolutePath);
        FileUtils.copyFile(source ,destination);
        return absolutePath;
    }
}
