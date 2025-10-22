package pageObjectModels;

import PageFactory.PWFactory;
import com.microsoft.playwright.Locator;
import io.cucumber.datatable.DataTable;
import locators.LocatorsMap;
import org.testng.Assert;
import PageFactory.constant;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PremisesPageObject extends PWFactory {
    public LocatorsMap locators = new LocatorsMap();
    CommonPageObject commonPage = new CommonPageObject();
    public static String facilityName;

    public PremisesPageObject() {
        System.out.println("User is on the Premises Page");
    }

    public void creatingPremise() {
        commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("Create Premises")));
    }

    public void dropdownForCreatingNewPremise(String dropdownOption) {
        try {
            commonPage.waitForItemToVisible("cratePremiseDropdown");
            commonPage.nssSelectDropDownUsingLocator(getPage().locator(locators.locatorsPath.get("cratePremiseDropdown")), dropdownOption);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void createPremiseForm(String Name, DataTable dt) {
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        commonPage.fillUsingLocator(getPage().locator(locators.locatorsPath.get("Name")), Name + " - " + constant.getTodaysDate());
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void clickOnCreateBtn(String createBtn) {
        switch (createBtn) {
            case "Create My Premise":
                commonPage.waitForItemToVisible("formCreatePremise");
                commonPage.createButton("formCreatePremise");
                commonPage.waitForLocatorToVisible(getPage().locator(locators.locatorsPath.get("uploadImage")));
                getPage().locator("[role='listitem']:nth-child(1) .text-body1").waitFor(new Locator.WaitForOptions().setTimeout(1000));
                String premiseId = getPage().locator("[role='listitem']:nth-child(1) .text-body1").innerText();
                PWFactory.premiseId.set(premiseId);
                break;

            case "Create Asset Part":
                commonPage.createButton("formCreateParts");
                commonPage.waitForVisibility(".q-panel .q-card .q-scrollarea");
                getPage().locator("[role='listitem']:nth-child(1) .text-body1").waitFor(new Locator.WaitForOptions().setTimeout(1000));
                String partId = getPage().locator("[role='listitem']:nth-child(1) .text-body1").innerText();
                PWFactory.partId.set(partId);
                break;

            case "Create Asset":
                commonPage.createButton("formCreateAssets");
                commonPage.waitForVisibility(".q-panel .q-card .q-scrollarea");
                getPage().locator("[role='listitem'] .q-gutter-x-sm div.col-auto:nth-child(1)").waitFor(new Locator.WaitForOptions().setTimeout(5000));
                String assetId = getPage().locator("[role='listitem'] .q-gutter-x-sm div.col-auto:nth-child(1)").innerText();
                PWFactory.assetId.set(assetId);
                System.out.println(assetId);
                break;

            case "Create Work Order":
                commonPage.createButton("formCreateWorkOrder");
                commonPage.waitForVisibility(".q-panel .q-card .q-scrollarea");
                getPage().locator("[role='listitem']:nth-child(1) .text-body1").waitFor(new Locator.WaitForOptions().setTimeout(5000));
                String workOrderId = getPage().locator("[role='listitem']:nth-child(1) .text-body1").innerText();
                PWFactory.workOrderId.set(workOrderId);
                break;

            case "Create Request":
                commonPage.createButton("formCreateRequest");
                commonPage.waitForVisibility(".q-panel .q-card .q-scrollarea");
                getPage().locator("[role='listitem']:nth-child(1) .text-body1").waitFor(new Locator.WaitForOptions().setTimeout(5000));
                String requestId = getPage().locator("[role='listitem']:nth-child(1) .text-body1").innerText();
                PWFactory.requestId.set(requestId);
                break;

            case "Create Work Order Schedule":
                commonPage.createButton("formCreateWorkOrderScheduleBtn");
                commonPage.waitForVisibility(".q-panel .q-card .q-scrollarea");
                getPage().locator("[role='listitem']:nth-child(1) .text-body1").waitFor(new Locator.WaitForOptions().setTimeout(5000));
                String workOrderScheduleId = getPage().locator("[role='listitem']:nth-child(1) .text-body1").innerText();
                PWFactory.workOrderScheduleId.set(workOrderScheduleId);
                break;

            case "Create Vendor":
                commonPage.createButton("formCreateVendorBtn");
                commonPage.waitForVisibility(".q-panel .q-card .q-scrollarea");
                getPage().locator("[role='listitem']:nth-child(1) .text-body1").waitFor(new Locator.WaitForOptions().setTimeout(5000));
                String vendorId = getPage().locator("[role='listitem']:nth-child(1) .text-body1").innerText();
                PWFactory.vendorId.set(vendorId);
                break;
        }
    }

    public void clickOnBudgetTab() {
        commonPage.waitForItemToVisible("budgetTab");
        commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("budgetTab")));
    }

    public void addBudgetInformation(DataTable dt) {
        try {
            commonPage.waitForItemToVisible("addBudget");
            commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("addBudget")));
            commonPage.waitForItemToVisible("Budget Type");
            List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
            if (inputTable.size() > 0) {
                commonPage.writeDataToFields(inputTable.get(0));
                if (getPage().locator(locators.locatorsPath.get("End Date")).isEditable()) {
                    commonPage.clickFunction("Total");
                }
            }
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void saveBudgetFields() {
        try {
            int recordBeforeJob;
            String records;
            commonPage.waitForItemToVisible("saveBudget");
            commonPage.clickFunction("saveBudget");
            commonPage.waitForLocatorToVisible(getPage().locator(".q-table__bottom .q-table__control:nth-child(3) span"));
            records = getPage().locator(".q-table__bottom .q-table__control:nth-child(3) span").textContent();
            int recordAfterJob = Integer.parseInt(records.substring(records.indexOf("f") + 2));
            if (!(recordAfterJob == 1)) {
                Assert.fail("Unable to save the Budget, something is wrong in the Budget form");
            }
            logger.info("Budget Information is added successfully");
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void verifyUsageAndRemainingBudget(double usage, double remaining) {
        logger.info("Verify the Usage and Remaining Budget");
        getPage().locator(".clickable-row .q-td:nth-child(3) div").isVisible();
        String acutalUsageText = getPage().locator(".clickable-row .q-td:nth-child(3) div").textContent();
        acutalUsageText = acutalUsageText.replace(",", "");
        double acutalUsage = Double.parseDouble(acutalUsageText);
        String acutalRemainingText = getPage().locator(".clickable-row .q-td:nth-child(4) div").textContent();
        acutalRemainingText = acutalRemainingText.replace(",", "");
        double acutalRemaining = Double.parseDouble(acutalRemainingText);
        System.out.println("Actual usage : " + acutalUsage + " Actual Remaining :" + acutalRemaining);
        Assert.assertEquals(usage, acutalUsage, "Budget Usage not matching. Expected: " + usage + " but got: " + acutalUsage);
        Assert.assertEquals(remaining, acutalRemaining, "Budget Remaining not matching. Expected: " + remaining + " but got: " + acutalRemaining);
        logger.info("Premise Usage and Remaining Budget is correct");
    }

    public void selectingExistingEntityRecord(String entityType) {
        logger.info("User is going to select the existing entity record: " + entityType);
        switch (entityType) {
            case "NLM Premise":
                commonPage.clickUsingLocator(getPage().locator("#request-premise"));
                commonPage.waitForLocatorToVisible(getPage().locator("[role='listbox'] .q-virtual-scroll__content [role='listitem']:nth-child(2)"));
                boolean valueSelected = false;
                while (!valueSelected) {
                    Locator dropdownItems = getPage().locator("[role='listbox'] .q-virtual-scroll__content [role='listitem']");
                    int itemCount = dropdownItems.count();
                    System.out.println(dropdownItems.count());
                    for (int i = 0; i < itemCount; i++) {
                        Locator item = dropdownItems.nth(i);
                        // Check if the item is disabled (you might use hasClass, isDisabled, etc.)
                        boolean isDisabled = item.getAttribute("class").contains("disabled"); // adjust per your app
                        if (!isDisabled) {
                            item.click();
                            valueSelected = true;
                            break;
                        }
                    }
                    if (!valueSelected) {
                        Locator nextPageButton = getPage().locator(".q-menu .q-table__bottom .q-btn:nth-child(4) .q-icon");
                        if (nextPageButton.isVisible() && !nextPageButton.isDisabled()) {
                            nextPageButton.click();
                            commonPage.waitForSpinner();
                        } else {
                            throw new RuntimeException("No enabled dropdown values found in any page.");
                        }
                    }
                }
                break;
        }
    }

    public void selectNLMPremiseManagerAndDescription(DataTable dt) {
        logger.info("user is Filling NLM Premise Definition Page!!!");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void ClickOnVendorTabAndAttachVendor() {
        String tabLocator = "#premisesDetailsVendorsTab";
        commonPage.getPage().waitForSelector(tabLocator).click();
        commonPage.clickUsingLocator(getPage().locator(".q-table__container #attachVendorsBtn"));
        commonPage.waitForLocatorToVisible(getPage().locator(".q-card #attachVendorsDialogDisplayIdFilter"));
        commonPage.fillUsingLocator(getPage().locator("#attachVendorsDialogDisplayIdFilter"), PWFactory.vendorId.get());
        String vendrosRecordString = getPage().waitForSelector(".q-table__bottom .q-table__control:nth-child(3) span").textContent();
        int vendorsRecord = Integer.parseInt(vendrosRecordString.substring(vendrosRecordString.indexOf("f") + 2));
        if (!(vendorsRecord == 1)) {
            Assert.fail("Searched Vendors Records are more then 1");
        }
        commonPage.clickUsingLocator(getPage().locator("#attachVendorsDialogAttachBtn"));
        getPage().waitForSelector("#attachVendorsDialogCloseBtn").click();
        String attachedVendorsRecord = getPage().waitForSelector(".q-table__container:nth-child(2) .q-table__control:nth-child(3) .q-table__bottom-item").textContent();
        int vendorsAttached = Integer.parseInt(attachedVendorsRecord.substring(attachedVendorsRecord.indexOf("f") + 2));
        if (!(vendorsAttached == 1)) {
            Assert.fail("Attached Parts records are not matched");
        }
    }

    public void savingFacilityName() {
        logger.info("User is going to save the Facility Name");
        facilityName = getPage().locator(".q-field:nth-child(2) .q-field__inner #premisesDefinitionNameInput").inputValue();
    }

    public void fillingFormOfMyPremiseExistingNLA(DataTable dt){
        logger.info("User is going to fill the form of My Premise Existing NLA!!!!");
        List<Map<String, String>> formData = dt.asMaps(String.class, String.class);
        if (formData.size() > 0) {
            try {
                commonPage.writeDataToFields(formData.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void attachingNLMPremiseName(String entityName) {
        logger.info("User is going to attach NLM Premise Name!!!!");
        switch (entityName) {
            case "Parts & Inventory":
                commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("Premises Dropdown")));
                commonPage.clickOnDropdownToTypeAndSelectValue(getPage().locator(locators.locatorsPath.get("Premises Dropdown")), facilityName);
                break;

            case "Asset":
                commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("AssetPremises Dropdown")));
                commonPage.clickOnDropdownToTypeAndSelectValue(getPage().locator(locators.locatorsPath.get("AssetPremises Dropdown")), facilityName);
                break;
        }
    }
}