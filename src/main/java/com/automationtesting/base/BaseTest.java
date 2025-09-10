package com.automationtesting.base;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.automationtesting.utils.configReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
    protected WebDriver driver;
    protected Properties prop;

    @BeforeMethod
    public void setup() {
        // Load properties
        prop = configReader.initProperties();
        String browser = prop.getProperty("browser").toLowerCase();
        String url = prop.getProperty("url");

        // Launch browser based on config
        switch (browser) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;
            case "edge":
            	try {
            		 WebDriverManager.edgedriver().setup();
                     driver = new EdgeDriver();	
				} catch (Exception e) {
					System.setProperty("webdriver.edge.driver", "C:\\Users\\vikra\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		                driver = new EdgeDriver();
					// TODO: handle exception
				}
               
                break;
            default:
                throw new RuntimeException("Browser not supported: " + browser);
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(url);
    }

    @AfterMethod
    public void closeEntireWindow() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Screenshot utility
    public void takeScreenshot(String imgPath) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File image = ts.getScreenshotAs(OutputType.FILE);
        File file = new File(imgPath);
        FileUtils.copyFile(image, file);
    }
}
