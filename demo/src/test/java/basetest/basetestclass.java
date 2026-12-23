package basetest;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class basetestclass {

    public static WebDriver driver;
    public Properties p;

    @BeforeClass
    @Parameters({"browser", "os"})
    public void setup(String br, String os) throws IOException {

        FileReader file = new FileReader(".\\src\\test\\java\\resources\\config.properties");
        p = new Properties();
        p.load(file);

        String executionEnv = p.getProperty("execution_env").trim();

        if (executionEnv.equalsIgnoreCase("remote")) {
            DesiredCapabilities capabilities = new DesiredCapabilities();

            // OS
            if (os.equalsIgnoreCase("windows")) {
                capabilities.setPlatform(Platform.WIN11);
            } else if (os.equalsIgnoreCase("linux")) {
                capabilities.setPlatform(Platform.LINUX);
            } else if (os.equalsIgnoreCase("mac")) {
                capabilities.setPlatform(Platform.MAC);
            } else {
                System.out.println("No matching os: " + os);
                return;
            }

            // Browser
            switch (br.toLowerCase()) {
                case "chrome":
                    capabilities.setBrowserName("chrome");
                    break;
                case "edge":
                    capabilities.setBrowserName("MicrosoftEdge");
                    break;
                case "firefox":
                    capabilities.setBrowserName("firefox");
                    break;
                default:
                    System.out.println("No matching browser: " + br);
                    return;
            }

driver = new RemoteWebDriver(new URL("http://192.168.29.133:4444"), capabilities);
} 
        else if (executionEnv.equalsIgnoreCase("local")) {
            switch (br.toLowerCase()) {
                case "edge":
                    driver = new EdgeDriver();
                    break;
                case "firefox":
                    driver = new FirefoxDriver();
                    break;
                case "chrome":
                default:
                    driver = new ChromeDriver();
                    break;
            }
            driver.manage().window().maximize();
        }
    }

    // @AfterClass
    // public void teardown() {
    //     if (driver != null) {
    //         driver.quit();
    //     }
    // }

    public String captureScreen(String tname) throws IOException {

                            String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

                            TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
                            File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

                            String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";
                            File targetFile = new File(targetFilePath);

                            sourceFile.renameTo(targetFile);

                            return targetFilePath;

                            }
}
