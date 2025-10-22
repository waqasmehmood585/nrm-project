package PageFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Properties;
import java.util.logging.Logger;

import org.testng.Assert;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import listners.CustomAbstractTestNGCucumberTests;

public class PWFactory {
    public static Properties properties;
    public static Properties secreteProperties;
    public static final ThreadLocal<Browser> browser = new ThreadLocal<>();
    public static final ThreadLocal<Playwright> playwright = new ThreadLocal<>();
    public static final ThreadLocal<Page> page = new ThreadLocal<>();
    public static final ThreadLocal<BrowserContext> browserContext = new ThreadLocal<>();
    public static ThreadLocal<String> retryPath = new ThreadLocal<>();
    public static ThreadLocal<String> timeTCStart = new ThreadLocal<>();
    public static ThreadLocal<String> timeTCEnd = new ThreadLocal<>();
    public static ThreadLocal<String> csvPath = new ThreadLocal<>();
    public static ThreadLocal<String> tcCategory = new ThreadLocal<>();
    public static ThreadLocal<String> tcID = new ThreadLocal<>();
    public static ThreadLocal<String> tcCustomer = new ThreadLocal<>();
    public static ThreadLocal<String> tcFixVersion = new ThreadLocal<>();
    public static ThreadLocal<String> tcTitle = new ThreadLocal<>();
    public static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static ThreadLocal<String> CoreServiceVersion = new ThreadLocal<>();
    public static ThreadLocal<String> stackName = new ThreadLocal<>();
    public static ThreadLocal<Integer> retries = new ThreadLocal<>();
    public static ThreadLocal<String> durationTC = new ThreadLocal<>();
    public static ThreadLocal<String> partId = new ThreadLocal<>();
    public static ThreadLocal<String> workOrderId = new ThreadLocal<>();
    public static ThreadLocal<String> requestId = new ThreadLocal<>();
    public static ThreadLocal<String> assetId = new ThreadLocal<>();
    public static ThreadLocal<String> inspectionId = new ThreadLocal<>();
    public static ThreadLocal<String> premiseId = new ThreadLocal<>();
    public static ThreadLocal<String> workOrderScheduleId = new ThreadLocal<>();
    public static ThreadLocal<String> vendorId = new ThreadLocal<>();
    public static ThreadLocal<String> downloadedExcelFilePath = new ThreadLocal<>();
    public static ThreadLocal<String> checkForValidationFailures = new ThreadLocal<>();
    public Logger logger = Logger.getLogger(PWFactory.class.getName());

    public Playwright getPlaywright() {
        return playwright.get();
    }

    public BrowserContext getBrowserContext() {
        return browserContext.get();
    }

    public Page getPage() {
        return page.get();
    }

    public Browser getBrowser() {
        return browser.get();
    }

    public Page initializeBrowser(String browserName) {
        Boolean headLessDecider = Boolean.parseBoolean(properties.getProperty("HeadLess"));
        logger.info("Going to start Browser: " + browserName);
        playwright.set(Playwright.create());

        ArrayList<String> arguments = new ArrayList<>();
        arguments.add("--start-maximized");
        switch (browserName) {
            case "chrome":
                browser.set(playwright.get().chromium().launch(new LaunchOptions().setChannel(browserName).setHeadless(headLessDecider).setArgs(arguments)));
                break;
            case "chromium":
                browser.set(playwright.get().chromium().launch(new LaunchOptions().setHeadless(headLessDecider).setArgs(arguments)));
                break;
            case "msedge":
                browser.set(playwright.get().chromium().launch(new LaunchOptions().setChannel(browserName).setHeadless(headLessDecider).setArgs(arguments)));
                break;
            default:
                browser.set(playwright.get().chromium().launch(new LaunchOptions().setChannel(browserName).setHeadless(headLessDecider).setArgs(arguments)));
                break;
        }
        browserContext.set(browser.get().newContext(new NewContextOptions().setViewportSize(null)));
        page.set(browserContext.get().newPage());
        retryPath.set(CustomAbstractTestNGCucumberTests.retryPath);
        csvPath.set(CustomAbstractTestNGCucumberTests.csvPath);
        LocalDateTime currentDateTime = LocalDateTime.now();
        timeTCStart.set(currentDateTime.format(formatter));
        return getPage();
    }

    public Properties initilazeProperties(String propName) {
        try {

            FileInputStream fis = new FileInputStream("./src/main/java/Properties/" + propName);
            if (propName.contains("config")) {
                properties = new Properties();
                properties.load(fis);
                return properties;
            } else if (propName.contains("secrete")) {
                secreteProperties = new Properties();
                secreteProperties.load(fis);
                return secreteProperties;
            } else {
                Assert.fail("Property File Named " + propName + " not found.");
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String takeScreenshot() {

        String path = "cucumberFiles/" + System.currentTimeMillis() + ".png";
        page.get().screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));
        return path;
    }
}