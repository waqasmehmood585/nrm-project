package pageObjectModels;

import PageFactory.PWFactory;
import PageFactory.constant;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import io.cucumber.datatable.DataTable;
import locators.LocatorsMap;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class RequestsPageObject extends PWFactory {

    public CommonPageObject commonPage = new CommonPageObject();
    public LocatorsMap locators = new LocatorsMap();

    public RequestsPageObject() {
        System.out.println("User is on Work Orders  Page!!!!");
    }

    public void createRequestsBtn() {
        logger.info("User is creating the Request by clicking on Create Button");
        try {
            commonPage.clickFunction("createRequests");
            commonPage.waitForVisibility(".q-dialog .q-card");
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void createNewRequest(String name, DataTable dt) {
        logger.info("user is filling Information to Create New Request!!!");

        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        commonPage.fillUsingLocator(getPage().locator(locators.locatorsPath.get("Name")), name + " - " + constant.getTodaysDate());
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void requestDetail(DataTable dt) {
        logger.info("Going to fill the other filed values of Request");
        getPage().locator(locators.locatorsPath.get("Request MainAsset")).waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        getPage().locator(".col-4 #request-main-asset .text-negative .text-negative").waitFor(new Locator.WaitForOptions().setTimeout(5000));
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void clickOnWorkOrderTabAndAttachWO(String entity) {
        String tabLocator = "";
        switch (entity) {
            case "Request":
                tabLocator = ".q-tab#requesttDetailsWorkOrdersTab";
                break;
            case "Asset":
                tabLocator = "";
                break;
            case "Work Order":
                tabLocator = "";
                break;
            default:
                System.out.println("Unknown Entity");
        }
        commonPage.getPage().waitForSelector(tabLocator).click();
        commonPage.clickUsingLocator(getPage().locator(".q-table__container #attachWorkOrderBtn"));
        commonPage.waitForVisibility(".q-table .q-tr:nth-child(1) #attachWorkOrderDialogAttachBtn");
        commonPage.fillUsingLocator(getPage().locator("#attachWorkOrderDialogDisplayIdFilter"), PWFactory.workOrderId.get());
        String partsRecordString = getPage().waitForSelector("span.footer-text:nth-child(3)").textContent();
        int partsRecord = Integer.parseInt(partsRecordString.substring(partsRecordString.indexOf("f") + 2));
        if (!(partsRecord == 1)) {
            Assert.fail("Searched Parts Records are more then 1");
        }
        commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("WorkOrderDialogAttachBtn")));
        getPage().waitForSelector("#attachWorkOrderDialogCloseBtn").click();
        String attachedVendorsRecord = getPage().waitForSelector(" .q-table__container:nth-child(2) .q-table__control:nth-child(3) .q-table__bottom-item").textContent();
        int partsAttached = Integer.parseInt(attachedVendorsRecord.substring(attachedVendorsRecord.indexOf("f") + 2));
        if (!(partsAttached == 1)) {
            Assert.fail("Attached Parts records are not matched");
        }
    }

    public void selectingExistingAssetAndPremise(){
        logger.info("User is going to attach the existing Asset and Premise at Request Level!!!!");
        commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("Request MainAsset")));
        commonPage.clickOnDropdownToTypeAndSelectValue(getPage().locator(locators.locatorsPath.get("Request MainAsset")), AssetsPageObject.assetName);
        commonPage.handleWait(800);
        commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("Request Premises")));
        commonPage.clickOnDropdownToTypeAndSelectValue(getPage().locator(locators.locatorsPath.get("Request Premises")), PremisesPageObject.facilityName);
    }
}