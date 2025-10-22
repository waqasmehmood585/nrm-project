package pageObjectModels;

import java.util.Map;
import java.util.Map.Entry;
import java.util.logging.Level;
import java.nio.file.Paths;
import java.util.List;

import com.microsoft.playwright.PlaywrightException;
import org.testng.Assert;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;
import PageFactory.PWFactory;
import PageFactory.constant;
import io.cucumber.datatable.DataTable;
import locators.LocatorsMap;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CommonPageObject extends PWFactory {
    public LocatorsMap locators = new LocatorsMap();
    public Locator pageLocator;

    public void validateMessage(String messageType, DataTable dt) {
        String expMessage = dt.asList().get(0).toString().trim();
        String actualMessage;
        switch (messageType) {
            case "success":
                waitForLocatorToVisible(getPage().locator(locators.locatorsPath.get(messageType)));
                actualMessage = getPage().locator(locators.locatorsPath.get(messageType)).innerText();
                if (actualMessage.equalsIgnoreCase(expMessage)) {
                    System.out.println("Message as Expected: " + actualMessage);
                } else {
                    System.err.println("Actual Message is: " + actualMessage);
                    System.err.println("While Expected Message is: " + expMessage);
                    Assert.fail("Validation Fail");
                }
                break;
        }
    }

    public void clickUsingLocator(Locator locator) {
        waitForLocatorToVisible(locator);
        locator.click();
    }

    public void clickFunction(String itemName) throws Throwable {
        getPage().waitForLoadState(LoadState.LOAD);
        pageLocator = getPage().locator(locators.locatorsPath.get(itemName));
        clickUsingLocator(pageLocator);
    }

    public void fillUsingLocator(Locator locator, String value) {
        waitForLocatorToVisible(locator);
        locator.click();
        getPage().waitForTimeout(600);
        locator.fill(value);
        getPage().waitForTimeout(1000);
        System.out.println("Entered Data for Field: " + locator);
    }

    public void handleWait(double timeoutInMillis) {
        try {
            getPage().locator("#someElement").waitFor(new Locator.WaitForOptions()
                    .setTimeout(timeoutInMillis) // Set the timeout in milliseconds
            );
        } catch (PlaywrightException ex) {
            logger.info("Waited for " + timeoutInMillis + " milliseconds");
        }
    }

    public void writeDataToFields(Map<String, String> formData) throws Throwable {
        for (Entry<String, String> fvp : formData.entrySet()) {
            Locator field = getPage().locator(locators.locatorsPath.get(fvp.getKey()));
            waitForLocatorToVisible(field);
            String className = field.getAttribute("class");
            try {
                if (className.contains("q-select")) {
                    System.out.println(fvp.getValue());
                    if (!fvp.getValue().equalsIgnoreCase("null")) {
                        nssSelectDropDownUsingLocator(field, fvp.getValue());
                    }
                } else if (className.contains("q-field") && !className.contains("q-select")) {
                    if (!fvp.getValue().equalsIgnoreCase("null")) {
                        fillUsingLocator(field, fvp.getValue());
                    }
                } else if (className.contains("q-checkbox")) {
                    checkBoxOrRadioClickUsingLocators(field, fvp.getValue());
                } else if (className.contains("q-toggle")) {
                    System.out.println("Write Code for Toggle");
                } else if (className.contains("q-editor")) {
                    System.out.println("Write Code for Editor");
                } else {
                    System.out.println("Element not Defined " + className);
                }
            } catch (Exception e) {
                System.out.println(className);
                System.out.println("Exception field " + field + e);
            }
        }
    }

    public String getPageURL() {
        String pageURL = getPage().url();
        System.out.println("Page URL = " + pageURL);
        return pageURL;
    }

    public String getPageTitle() {
        String pageTitle = getPage().title();
        System.out.println("Page Title = " + pageTitle);
        return pageTitle;
    }

    public void pageNavigate(String pageURL) {
        switch (pageURL) {
            case "cockpit":
                if (constant.runOnNCP) {
                    getPage().navigate(constant.Cockpit);
                }
                break;
            case "Product Center":
                getPage().navigate(constant.ProductCenter);
                break;
            case "NRM":
                if (constant.runOnNCP) {
                    getPage().navigate(constant.NRM);
                } else {
                    getPage().navigate(constant.nrmLocal);
                    getStackInfo();
                    try {
                        LoginTest loginTest = new LoginTest();
                        loginTest.secret("nrmLocal");
                    } catch (Throwable e) {
                        throw new RuntimeException(e);
                    }
                }
                break;
            default:
                logger.log(Level.SEVERE, "No URL Defined for this Page: " + pageURL);
                Assert.fail("No URL Defined for this Page: " + pageURL);
                break;
        }
    }

    public void switchSection(String sectionToSwitch) {
        //Locator locate = page.getByText(sectionToSwitch);
        getPage().locator("xpath=/html/body/div[1]/div/div[1]/aside/div/div/div[1]/div/div/div[2]/div/div[2]/div/div[2]/div[2]").click();
    }

    public void waitForLocatorToVisible(Locator locator) {
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    }

    public void waitForLocatorToBeHidden(Locator locator) {
        locator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
    }

    public void waitForItemToVisible(String itemName) {
        pageLocator = getPage().locator(locators.locatorsPath.get(itemName));
        pageLocator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    }

    public void waitForVisibility(String cssSelector) {
        Locator pageLocator = getPage().locator(cssSelector);
        pageLocator.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    }

    public void createButton(String clickOnCreate) {
        String locatorValue = locators.locatorsPath.get(clickOnCreate);
        pageLocator = getPage().locator(".q-dialog .q-card " + locatorValue);
        clickUsingLocator(pageLocator);
    }

    public void readTcInfo(DataTable dt) {
        List<Map<String, String>> testCaseInfo = dt.asMaps(String.class, String.class);
        for (Map<String, String> row : testCaseInfo) {
            tcID.set(row.get("tcID"));
            tcCategory.set(row.get("tcCategory"));
            tcTitle.set(row.get("tcTitle"));
            tcFixVersion.set(row.get("tcFixVersion"));
            tcCustomer.set(row.get("tcCustomer"));
        }
        System.out.println("Following Data has been Captured");
        System.out.println("Test Case ID : " + tcID.get());
        System.out.println("Test Case Category : " + tcCategory.get());
        System.out.println("Test Case Title : " + tcTitle.get());
        System.out.println("Test Case Fix Version : " + tcFixVersion.get());
        System.out.println("Test Case Customer Name : " + tcCustomer.get());
    }

    public void nssSelectDropDownUsingLocator(Locator dropList, String itemToSelect) throws Throwable {
        waitForLocatorToVisible(dropList);
        clickUsingLocator(dropList);
        getPage().waitForTimeout(500);
        if (getPage().locator(".q-menu .q-px-sm input.q-placeholder").isVisible()) {
            waitForLocatorToBeHidden(getPage().locator(locators.locatorsPath.get("waitForSpinner")));
            clickOnDropdownToTypeAndSelectValue(dropList, itemToSelect);
        } else {
            waitForLocatorToVisible(getPage().locator("div[role='option']:nth-child(1) span"));
            String[] items = itemToSelect.split(",");
            for (String item : items) {
                item = item.trim();
                // If there are multiple options in the dropdown, check for the item to select
                int numOptions = getPage().locator("div[role='option']").count();
                // Wait for the item to be available in the options list
                boolean itemFound = false;
                for (int i = 0; i < numOptions; i++) {
                    String optionText = getPage().locator("div[role='option']:nth-child(" + (i + 1) + ") span").innerText();
                    if (optionText.equals(item)) {
                        itemFound = true;
                        break;
                    }
                }
                // Ensure that the desired item exists before selecting
                if (itemFound) {
                    Locator optionLocator = getPage().locator("div[role='option'] span").getByText(item, new Locator.GetByTextOptions().setExact(true));
                    waitForLocatorToVisible(optionLocator);
                    clickUsingLocator(optionLocator);
                } else {
                    throw new Exception("Item '" + itemToSelect + "' not found in dropdown");
                }
                getPage().waitForTimeout(500);
                int sizeofDropdown = getPage().locator("div[role='option']:nth-child(1) span").count();
                if (sizeofDropdown == 1) {
                } else {
                    waitForLocatorToBeHidden(getPage().locator("div[role='option']:nth-child(1) span"));
                }
                System.out.println("Successfully selected: " + itemToSelect);
            }
        }
    }

    public void clickOnDropdownToTypeAndSelectValue(Locator dropList, String itemToSelect) {

        String[] items = itemToSelect.split(",");
        int itemSize = items.length;
        for (String item : items) {
            item = item.trim();
            getPage().locator(".q-menu .q-px-sm input.q-placeholder").clear();
            fillUsingLocator(getPage().locator(".q-menu .q-px-sm input.q-placeholder"), item);
            waitForLocatorToBeHidden(getPage().locator(locators.locatorsPath.get("waitForSpinner")));
            getPage().waitForTimeout(500);
            waitForVisibility(".q-menu .q-virtual-scroll__content .q-item:nth-child(1)");
            getPage().locator(".q-menu .q-virtual-scroll__content .q-item:nth-child(1)").getByText(item).click();
        }
        if (itemSize != 1) {
            clickUsingLocator(dropList);
            waitForLocatorToBeHidden(getPage().locator(".q-menu .q-item .q-checkbox"));
        }
    }

    public void checkBoxOrRadioClickUsingLocators(Locator locator, String state) {
        switch (state.toLowerCase()) {
            case "check":
                locator.check();
                break;
            case "uncheck":
                locator.uncheck();
                break;
        }
    }

    public void uploadUsingLocator(String locatorKey, String fileName) {
        //user need to pass a key which will take selector from LocatorsMap Class
        // FileName should be with Extension i.e abc.pdf
        getPage().locator(locators.locatorsPath.get(locatorKey)).setInputFiles(Paths.get(fileName));
    }

    public void getStackInfo() {
        if (constant.runOnNCP) {
            int envSize = getPage().locator("#app .application--wrap li:nth-child(1) table tbody tr").count();
            for (int index = 1; index <= envSize; index++) {
                String envName = getPage().locator("#app .application--wrap li:nth-child(1) table tbody tr:nth-child(" + index + ") td:nth-child(1)").innerText();
                if (envName.equalsIgnoreCase(secreteProperties.getProperty("envName"))) {
                    CoreServiceVersion.set(getPage().locator("#app .application--wrap li:nth-child(1) table tbody tr:nth-child(" + index + ") td:nth-child(3)").innerText());
                    stackName.set(getPage().locator("#app .application--wrap li:nth-child(1) table tbody tr:nth-child(" + index + ") td:nth-child(4)").innerText());
                    getPage().locator("#app .application--wrap li:nth-child(1) table tbody tr:nth-child(" + index + ") td:nth-child(1)").click();
                    break;
                }
            }
        } else {
            CoreServiceVersion.set("");
            stackName.set("Local");
        }
    }

    public void waitForSuccessPopup() {
        Locator successPopup = getPage().locator(".q-notification .q-notification__icon");
        successPopup.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        assertThat(successPopup).isVisible();
        successPopup.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
    }

    public void waitForSpinner() {
        Locator successPopup = getPage().locator(".q-spinner-mat");
        successPopup.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        assertThat(successPopup).isVisible();
        successPopup.waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
    }
}