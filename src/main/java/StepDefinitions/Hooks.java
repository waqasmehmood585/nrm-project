package StepDefinitions;

import java.io.IOException;

import com.microsoft.playwright.Page;
import PageFactory.CommonExcelValidation;
import PageFactory.PWFactory;
import PageFactory.constant;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import listners.RetryAnalyzer;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;

public class Hooks extends PWFactory {

    @Before
    public void beforeScenario() {
        properties = initilazeProperties("config.properties");
        secreteProperties = initilazeProperties("secrete.properties");
        page.set(initializeBrowser(properties.getProperty("Browser")));
        logger.info("Browser initialized");
    }

    @After
    public void afterScenario(Scenario scenario) {
        try {
            CommonExcelValidation.endTime(scenario);
            logger.info("Inside the after method");
            String testCaseID = tcID.get();
            int maxCount = constant.maxReTryCount;
            if (page.get() != null) {
                if (scenario.isFailed()) {
                    if (retries.get() == null) {
                        retries.set(1);
                        RetryAnalyzer.reTryCount.set(0);
                    } else {
                        retries.set(retries.get() + 1);
                        RetryAnalyzer.reTryCount.set(RetryAnalyzer.reTryCount.get() + 1);
                    }
                    logger.info("Test case " + testCaseID + " is Failed... Retried " + RetryAnalyzer.reTryCount.get() + " times.");
                    if (RetryAnalyzer.reTryCount.get() == maxCount) {
                        CommonExcelValidation.addResultsInCSVFile(testCaseID, "FAILED");
                        retries.remove();
                    }
                } else { // For Scenario Passed
                    retries.set(1);
                    CommonExcelValidation.addResultsInCSVFile(testCaseID, "PASSED");
                    //releasingAllSourcesBeforeClosingTheTestCase();
                    //takeScreenShot(testCaseID);
                    retries.remove();

                }
            }
            releasingAllSourcesBeforeClosingTheTestCase();
        } catch (Exception exception) {
            logger.info("Method tearDownAndScreenShotOnFailure is failed \n" + exception.getMessage());
            releasingAllSourcesBeforeClosingTheTestCase();
        }
    }

    @AfterStep
    public void captureImageAndAttachToReport(Scenario scenario) throws IOException {
        byte[] screenshotBytes = getPage().screenshot(new Page.ScreenshotOptions().setFullPage(true));
        if (scenario.isFailed()) {
            scenario.attach(screenshotBytes, "image/png", "Screenshot on failure");
        } else {
            scenario.attach(screenshotBytes, "image/png", "Screenshot on Success");
        }
    }

    public void releasingAllSourcesBeforeClosingTheTestCase() {

        CoreServiceVersion.remove();
        stackName.remove();
        //	downloadedExcelFilePath.remove();
        timeTCStart.remove();
        timeTCEnd.remove();
        durationTC.remove();
        tcCategory.remove();
        tcID.remove();
        csvPath.remove();
        //retries.remove();
        checkForValidationFailures.remove();
        partId.remove();
        workOrderId.remove();
        requestId.remove();
        workOrderScheduleId.remove();
        vendorId.remove();
        assetId.remove();
        premiseId.remove();
        inspectionId.remove();
        if (getBrowserContext() != null)
            getBrowserContext().close();
        browserContext.remove();
        if (getBrowser() != null)
            getBrowser().close();
        browser.remove();
        if (getPage() != null)
            getPage().close();
        page.remove();
        if (getPlaywright() != null)
            getPlaywright().close();
        playwright.remove();
    }
}