package pageObjectModels;

import PageFactory.PWFactory;
import PageFactory.constant;
import com.microsoft.playwright.Locator;
import io.cucumber.datatable.DataTable;
import locators.LocatorsMap;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class AssetsPageObject extends PWFactory {
    public CommonPageObject commonPage = new CommonPageObject();
    public LocatorsMap locators = new LocatorsMap();
    public static String assetName;

    public AssetsPageObject() {
        System.out.println("User is on Assets Page!!!!");
    }

    public void createAssetsBtn() {
        logger.info("User is creating the Asset by clicking on Create Button");
        try {
            commonPage.clickFunction("createAssets");
            commonPage.waitForVisibility(".q-dialog .q-card");
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void dropdownForCreatingNewAsset(String dropdownOption) {
        try {
            commonPage.waitForItemToVisible("crateAssetDropdown");
            commonPage.nssSelectDropDownUsingLocator(getPage().locator(locators.locatorsPath.get("crateAssetDropdown")), dropdownOption);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void createNewAsset(String Name, String Category, DataTable dt) {
        logger.info("user is filling Information to Create New Asset!!!");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        commonPage.fillUsingLocator(getPage().locator(locators.locatorsPath.get("Name")), Name + " - " + constant.getTodaysDate());
        try {
            commonPage.nssSelectDropDownUsingLocator(getPage().locator(locators.locatorsPath.get("Asset Categories")), Category);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void AddAssetDetail(DataTable dt) {
        logger.info("user is Filling Asset Defination Page!!!");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void ChangeDownTimeAndAssetStatus(String DownTime, String AssetStatus) {
        try {
            commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("DownTimeStatus")));
            getPage().locator(".q-menu .q-item:nth-child(1)").waitFor(new Locator.WaitForOptions().setTimeout(5000));
            commonPage.handleWait(500);
            if (!DownTime.equalsIgnoreCase("")) {
                int dropDwnSize = getPage().locator(".q-position-engine .q-item").count();
                for (int i = 1; i < dropDwnSize; i++) {
                    String dropName = getPage().locator(".q-position-engine .q-item:nth-child(" + i + " )").innerText();
                    if (dropName.equalsIgnoreCase(DownTime)) {
                        commonPage.clickUsingLocator(getPage().locator(".q-position-engine .q-item:nth-child(" + i + " )"));
                        commonPage.waitForVisibility("button[type='submit']");
                        System.out.println(getPage().locator(".q-card .q-toolbar[role='toolbar'] .q-toolbar__title").textContent());
                        commonPage.clickUsingLocator(getPage().locator("button[type='submit']"));
                        commonPage.handleWait(500);
                        break;
                    }
                }
            }
            commonPage.waitForVisibility(".text-body1:nth-child(2)  .q-chip.text-red");
            commonPage.clickUsingLocator(getPage().locator(".text-body1:nth-child(2)  .q-chip.text-red"));
            if (!AssetStatus.equalsIgnoreCase("")) {
                commonPage.waitForVisibility(".q-menu .q-item:nth-child(1)");
                int dropDownSize = getPage().locator(".q-menu .q-item").count();
                for (int i = 1; i <= dropDownSize; i++) {
                    String readyTabtext = getPage().locator(".q-menu .q-item:nth-child(" + i + ")").innerText();
                    if (readyTabtext.equalsIgnoreCase(AssetStatus)) {
                        commonPage.clickUsingLocator(getPage().locator(".q-menu .q-item:nth-child(" + i + ")"));
                        break;
                    }
                }
                commonPage.handleWait(500);
            }
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void ClickOnPartTabAndAttachPart(String entity) {
        String tabLocator = "";
        switch (entity) {
            case "Asset":
                tabLocator = ".q-tab#assetDetailsPartsTab";
                break;
            case "Work Order":
                tabLocator = ".q-tab#workOrderDetailsPartsTab";
            default:
                System.out.println("Unknown Entity");
        }
        commonPage.getPage().waitForSelector(tabLocator).click();
        commonPage.clickUsingLocator(getPage().locator(".q-table__container #attachPartsBtn"));
        commonPage.fillUsingLocator(getPage().locator("#attachPartsDialogDisplayIdFilter"), PWFactory.partId.get());
        String partsRecordString = getPage().waitForSelector("span.footer-text:nth-child(3)").textContent();
        int partsRecord = Integer.parseInt(partsRecordString.substring(partsRecordString.indexOf("f") + 2));
        if (!(partsRecord == 1)) {
            Assert.fail("Searched Parts Records are more then 1");
        }
        commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("partsDialogAttachBtn")));
        getPage().waitForSelector("#attachPartsDialogCloseBtn").click();
        String attachedVendorsRecord = getPage().waitForSelector(" .q-table__container:nth-child(2) .q-table__control:nth-child(3) .q-table__bottom-item").textContent();
        int partsAttached = Integer.parseInt(attachedVendorsRecord.substring(attachedVendorsRecord.indexOf("f") + 2));
        if (!(partsAttached == 1)) {
            Assert.fail("Attached Parts records are not matched");
        }
    }

    public void selectNLAAsset(DataTable dt) {
        logger.info("user is Filling NLA Asset Creation Popup!!!");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
        commonPage.clickUsingLocator(getPage().locator("#fosAssetDropdown"));
        commonPage.waitForSpinner();
        commonPage.waitForLocatorToVisible(getPage().locator("[role='listbox'] [role='listitem']:nth-child(4)"));
        boolean valueSelected = false;
        while (!valueSelected) {
            Locator dropdownItems = getPage().locator("[role='listbox'] .q-virtual-scroll__content [role='listitem']");
            int itemCount = dropdownItems.count();
            for (int i = 0; i < itemCount; i++) {
                Locator item = dropdownItems.nth(i);
                boolean isDisabled = item.getAttribute("class").contains("disabled");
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
    }


    public void savingAssetName(){
        logger.info("User is going to save the Asset Name with Existing data created!!!");
         assetName = getPage().locator(".q-field:nth-child(2) .q-field__inner #assetDefinitionNameInput").inputValue();
    }
}