package pageObjectModels;

import PageFactory.PWFactory;
import PageFactory.constant;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import io.cucumber.datatable.DataTable;
import locators.LocatorsMap;

import java.util.List;
import java.util.Map;

public class WorkOrdersPageObject extends PWFactory {

    public CommonPageObject commonPage = new CommonPageObject();
    public LocatorsMap locators = new LocatorsMap();

    public WorkOrdersPageObject() {
        System.out.println("User is on Work Orders  Page!!!!");
    }

    public void createWorkOrderBtn() {
        logger.info("User is creating the WorkOrder by clicking on Create Button");
        try {
            commonPage.clickFunction("createWorkOrder");
            commonPage.waitForVisibility(".q-dialog .q-card");
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void createNewWorkOrder(String name, DataTable dt) {
        logger.info("user is filling Information to Create New Work Order!!!");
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

    public void workOrderDetail(DataTable dt) {
        logger.info("Going to fill the other field values of WorkOrder");
        getPage().locator("label[for='workOrderDefinitionFinalCostInput'] .q-field__inner .q-field__control .q-field__append i").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        getPage().locator(".col-4 #workOrderDefinitionWorkTypeDropdown input[aria-label='Work Type']").waitFor(new Locator.WaitForOptions().setTimeout(1000));
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void workOrderDetailWithType(String type, DataTable dt) {
        logger.info("Going to fill the other field values of WorkOrder");
        getPage().locator(".col-4 #workOrderDefinitionWorkTypeDropdown input[aria-label='Work Type']").waitFor(new Locator.WaitForOptions().setTimeout(5000));
        if (type != null && !type.trim().isEmpty()) {
            try {
                commonPage.nssSelectDropDownUsingLocator(getPage().locator(locators.locatorsPath.get(("Work Type"))), type);
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
        getPage().locator(".col-4 #workOrderDefinitionWorkTypeDropdown span").waitFor(new Locator.WaitForOptions().setTimeout(5000));
        getPage().locator(".col-4 #workOrderDefinitionWorkTypeDropdown span").waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void clickOnLink(String entity) {
        switch (entity) {
            case "Premise":
                commonPage.clickUsingLocator(getPage().locator("#workOrderDefinitionOpenPremisesBtn span i"));
                commonPage.waitForLocatorToVisible(getPage().locator(locators.locatorsPath.get("uploadImage")));
                break;
            default:
                System.out.println("Unknown Entity");
        }
    }

    public void switchToInvoiceTabAnCreateInvoice(String name, DataTable dt) {
        commonPage.waitForLocatorToVisible(getPage().locator("#workOrderDetailsInvoicesTab"));
        commonPage.clickUsingLocator(getPage().locator("#workOrderDetailsInvoicesTab"));
        commonPage.clickUsingLocator(getPage().locator("#createInvoiceBtn"));
        commonPage.fillUsingLocator(getPage().locator(" input[aria-label='Invoice Name']"), name);
        commonPage.clickUsingLocator(getPage().locator(".q-card__section .q-btn--rectangle .notranslate"));
        logger.info("User is filling Invoice!!!");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
        commonPage.clickUsingLocator(getPage().locator(".q-card__section [type='submit']"));
        commonPage.waitForSuccessPopup();
        try {
            commonPage.nssSelectDropDownUsingLocator(getPage().locator(locators.locatorsPath.get(("InvoiceStatus"))), "Submitted");
            commonPage.waitForSuccessPopup();
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void switchToDefinitionTab(String entity) {
        String tabLocator = "";
        switch (entity) {
            case "Asset":
                tabLocator = "";
                break;
            case "Work Order":
                tabLocator = "#workOrderDetailsDefinitionTab";
            default:
                System.out.println("Unknown Entity");
        }
        commonPage.waitForLocatorToVisible(getPage().locator(tabLocator));
        commonPage.clickUsingLocator(getPage().locator(tabLocator));
        commonPage.handleWait(1000);
    }
    public void selectingExistingAsset(){
        logger.info("User is going to select the existing Asset!!!!");
        commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("woMainAsset")));
        commonPage.clickOnDropdownToTypeAndSelectValue(getPage().locator(locators.locatorsPath.get("woMainAsset")), AssetsPageObject.assetName);
    }
}