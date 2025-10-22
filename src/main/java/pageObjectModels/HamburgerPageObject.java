package pageObjectModels;

import PageFactory.PWFactory;
import locators.LocatorsMap;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class HamburgerPageObject extends PWFactory {

    public CommonPageObject commonPage = new CommonPageObject();
    public LocatorsMap locators = new LocatorsMap();

    public HamburgerPageObject() {
        System.out.println("Opening Hamburger menu");
    }

    public void openHamburgerMenuAndClickOnOptions(String mainOption, String subOption, String option) {
        try {
            commonPage.waitForItemToVisible("hamburgerMenu");
            commonPage.clickFunction("hamburgerMenu");
            commonPage.waitForVisibility("#q-app .main-menu .q-drawer");
            if (!mainOption.equalsIgnoreCase("")) {
                String mainOptionCssSelector = "#q-app .main-menu .q-drawer #" + menuItemCSSSelectorIds(mainOption);
                commonPage.clickUsingLocator(getPage().locator(mainOptionCssSelector));
            }
            if (!subOption.equalsIgnoreCase("")) {
                String subOptionCssSelector = "#q-app .main-menu .q-drawer #" + subMenuItemCSSSelectorIds(subOption);
                commonPage.clickUsingLocator(getPage().locator(subOptionCssSelector));
            }
            commonPage.waitForLocatorToVisible(getPage().locator(locators.locatorsPath.get("waitForSpinner")));
            commonPage.waitForLocatorToBeHidden(getPage().locator(locators.locatorsPath.get("waitForSpinner")));

        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public String menuItemCSSSelectorIds(String optionName) {
        String ids = null;
        switch (optionName) {
            case "My Premises":
                ids = "myPremisesItem";
                break;
            case "Directories":
                ids = "directoryExpansionItem";
                break;
            case "Inspections":
                ids = "inspectionsExpansionItem";
                break;
            case "My Requests":
                ids = "myRequestsItem";
                break;
            case "My Work Orders":
                ids = "myWorkOrdersItem";
                break;
            case "My Assets":
                ids = "myAssetsItem";
                break;
            case "My Inspections":
                ids = "myInspectionsItem";
                break;
            case "Admin":
                ids = "administrationExpansionItem";
                break;
        }
        return ids;
    }

    public String subMenuItemCSSSelectorIds(String subOption) {
        String ids = null;
        switch (subOption) {
            case "Parts & Inventory":
                ids = "assetPartsItem";
                break;
            case "Assets":
                ids = "assetListItem";
                break;
            case "Work Orders":
                ids = "workOrdersItem";
                break;
            case "Requests":
                ids = "requestsItem";
                break;
            case "Inspections":
                ids = "inspectionsItem";
                break;
            case "Work Order Schedule":
                ids = "workOrderTemplatesItem";
                break;
            case "Vendors":
                ids = "vendorsItem";
                break;
        }
        return ids;
    }
}