package testCases;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;

import java.io.*;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

public class BaseTest {
    private static   ThreadLocal<WebDriver> threadLocal=new ThreadLocal<>();
     WebDriver driver;
    public static WebDriver getThreadLocal() {
      return threadLocal.get();
    }

    public static void setThreadLocal(WebDriver driver) {
        threadLocal.set(driver);
    }

    Properties properties;
    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser"})
    void Setup(@Optional("chrome")String br) throws IOException {
        Properties properties1= new Properties();
        FileInputStream fileInputStream=new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties");
         properties = new Properties();
         properties.load(fileInputStream );
         switch (br)
        {
            case "chrome":
                driver= new ChromeDriver();
                setThreadLocal(driver);
                break;
            case "edge":
                driver= new EdgeDriver();
                setThreadLocal(driver);
                break;

            case "firefox":
                driver= new FirefoxDriver();
                setThreadLocal(driver);
                break;

            default:
                System.out.println("invalid browser");
                return;
        }

        getThreadLocal().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        getThreadLocal().get(properties.getProperty("appURL"));
        getThreadLocal().manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void Teardow(){
        driver.quit();
    }

    public String captureScreen(String tname) throws IOException {

        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());


        SimpleDateFormat simpleDateFormat=new SimpleDateFormat("");
        Date date=new Date();
        String time= simpleDateFormat.format(date);

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath=System.getProperty("user.dir")+"\\screenshot\\" + tname + "_" + timeStamp + ".png";
        File targetFile=new File(targetFilePath);

        sourceFile.renameTo(targetFile);

        return targetFilePath;

    }
}
