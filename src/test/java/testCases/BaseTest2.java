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

public class BaseTest2 {
    // 1. ThreadLocal container stays private and static
    private  final ThreadLocal<WebDriver> threadLocal = new ThreadLocal<>();
    protected Properties properties;
    public  WebDriver getThreadLocal() {
        return threadLocal.get();
    }

    public  void setThreadLocal(WebDriver driver) {
        threadLocal.set(driver);
    }





    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser"})
    public void Setup(@Optional("chrome") String br) throws IOException {
        // Cross-platform path using universal forward slashes
        String configPath = System.getProperty("user.dir") + "/src/test/resources/config.properties";

        try (FileInputStream fileInputStream = new FileInputStream(configPath)) {
            properties = new Properties();
            properties.load(fileInputStream);
        }

        // 2. Use an isolated local reference variable for initialization
        WebDriver localDriver;

        switch (br.toLowerCase()) {
            case "chrome":
                localDriver = new ChromeDriver();
                break;
            case "edge":
                localDriver = new EdgeDriver();
                break;
            case "firefox":
                localDriver = new FirefoxDriver();
                break;
            default:
                System.out.println("Invalid browser: " + br);
                return;
        }

        // 3. Bind the local driver directly to the running thread
        setThreadLocal(localDriver);

        getThreadLocal().manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        getThreadLocal().get(properties.getProperty("appURL"));
        getThreadLocal().manage().window().maximize();
    }

    @AfterMethod(alwaysRun = true)
    public void Teardown() {
        // 4. Safely pull and quit only this thread's specific browser instance
        if (getThreadLocal() != null) {
            getThreadLocal().quit();
            threadLocal.remove(); // Vital to prevent memory leaks in thread pools
        }
    }

    public String captureScreen(String tname) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

        // 5. Take the screenshot using the specific thread isolated driver context
        TakesScreenshot takesScreenshot = (TakesScreenshot) getThreadLocal();
        if (takesScreenshot == null) {
            throw new IllegalStateException("WebDriver context is null. Cannot capture screenshot.");
        }

        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath = System.getProperty("user.dir") + "/screenshot/" + tname + "_" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);

        sourceFile.renameTo(targetFile);
        return targetFilePath;
    }
}