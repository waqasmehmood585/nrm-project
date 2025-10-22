package pageObjectModels;

import PageFactory.PWFactory;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.WaitForSelectorState;
import locators.LocatorsMap;
import org.testng.Assert;

public class landingPageValidatePageObject extends PWFactory {

    public CommonPageObject commonPage = new CommonPageObject();
    public LocatorsMap locators = new LocatorsMap();

    public landingPageValidatePageObject() {
        System.out.println("Performing validations for sorting data on landing pages!!!!");
    }

    public void sortingOfDataOnLandingPages(String tabName) {
        logger.info("User is now sorting the data based on switch statements!!!!");
        switch (tabName) {
            case "Requests":
            case "My Requests":
                commonPage.clickUsingLocator(getPage().locator(".q-table .q-tr:nth-child(1) #searchResults-sortColumn-iconBtn:nth-child(1) .q-icon"));
                commonPage.handleWait(1000);
                getPage().locator(".q-table .q-tr:nth-child(1) .q-td:nth-child(1)  .table-data").waitFor(new Locator.WaitForOptions().setTimeout(5000).setState(WaitForSelectorState.VISIBLE));
                commonPage.clickUsingLocator(getPage().locator(".q-table .q-tr:nth-child(1) #searchResults-sortColumn-iconBtn:nth-child(1) .q-icon"));
                commonPage.handleWait(1000);
                boolean isMatched = false;
                String sortedRequestID = "";
                int sizeOfDisplayID = getPage().locator(".q-table .q-tr .q-td:nth-child(1)  .table-data").count();
                for (int i = 1; i < sizeOfDisplayID; i++) {
                    sortedRequestID = getPage().locator(".q-table .q-tr:nth-child(" + i + ") .q-td:nth-child(1)  .table-data").innerText();
                    if (sortedRequestID.equalsIgnoreCase(requestId.get())) {
                        logger.info("Sorted Request ID " + sortedRequestID + " from landing page is matched with the created Request ID " + requestId.get());
                        isMatched = true;
                        break;
                    }
                }
                if (!isMatched) {
                    Assert.fail("Sorted Request ID " + sortedRequestID + " from landing page is not matched with the created Request ID " + requestId.get());
                }
                break;
            case "Work Orders":
            case "My Work Orders":
                commonPage.handleWait(3000);
                commonPage.clickUsingLocator(getPage().locator(".q-table .q-tr:nth-child(1) #searchResults-sortColumn-iconBtn:nth-child(1) .q-icon"));
                commonPage.handleWait(1000);
                getPage().locator(".q-table .q-tr:nth-child(1) .q-td:nth-child(1)  .table-data").waitFor(new Locator.WaitForOptions().setTimeout(5000).setState(WaitForSelectorState.VISIBLE));
                commonPage.clickUsingLocator(getPage().locator(".q-table .q-tr:nth-child(1) #searchResults-sortColumn-iconBtn:nth-child(1) .q-icon"));
                commonPage.handleWait(1000);
                isMatched = false;
                String sortedWorkOrderID = "";
                sizeOfDisplayID = getPage().locator(".q-table .q-tr .q-td:nth-child(1)  .table-data").count();
                for (int i = 1; i < sizeOfDisplayID; i++) {
                    sortedWorkOrderID = getPage().locator(".q-table .q-tr:nth-child(" + i + ") .q-td:nth-child(1)  .table-data").innerText();
                    if (sortedWorkOrderID.equalsIgnoreCase(workOrderId.get())) {
                        logger.info("Sorted Work Order ID " + sortedWorkOrderID + " from landing page is matched with the created Work Order ID " + workOrderId.get());
                        isMatched = true;
                        break;
                    }
                }
                if (!isMatched) {
                    Assert.fail("Sorted Work Order ID " + sortedWorkOrderID + " from landing page is not matched with the created Work Order ID " + workOrderId.get());
                }
                break;
            case "Assets":
            case "My Assets":
                commonPage.handleWait(1000);
                commonPage.clickUsingLocator(getPage().locator(".q-table .q-tr:nth-child(1) #searchResults-sortColumn-iconBtn:nth-child(1) .q-icon"));
                commonPage.handleWait(1000);
                getPage().locator(".q-table .q-tr:nth-child(1) .q-td:nth-child(1)  .table-data").waitFor(new Locator.WaitForOptions().setTimeout(5000).setState(WaitForSelectorState.VISIBLE));
                commonPage.clickUsingLocator(getPage().locator(".q-table .q-tr:nth-child(1) #searchResults-sortColumn-iconBtn:nth-child(1) .q-icon"));
                commonPage.handleWait(1000);
                isMatched = false;
                String sortedAssetID = "";
                sizeOfDisplayID = getPage().locator(".q-table .q-tr .q-td:nth-child(1)  .table-data").count();
                for (int i = 1; i < sizeOfDisplayID; i++) {
                    sortedAssetID = getPage().locator(".q-table .q-tr:nth-child(" + i + ") .q-td:nth-child(1)  .table-data").innerText();
                    if (sortedAssetID.equalsIgnoreCase(assetId.get())) {
                        logger.info("Sorted Asset ID " + sortedAssetID + " from landing page is matched with the created Asset ID " + assetId.get());
                        isMatched = true;
                        break;
                    }
                }
                if (!isMatched) {
                    Assert.fail("Sorted Asset ID " + sortedAssetID + " from landing page is not matched with the created Asset ID " + assetId.get());
                }
                break;
            case "Parts & Inventory":
                commonPage.clickUsingLocator(getPage().locator(".q-table .q-tr:nth-child(1) #searchResults-sortColumn-iconBtn:nth-child(1) .q-icon"));
                commonPage.handleWait(1000);
                getPage().locator(".q-table .q-tr:nth-child(1) .q-td:nth-child(1)  .table-data").waitFor(new Locator.WaitForOptions().setTimeout(5000).setState(WaitForSelectorState.VISIBLE));
                commonPage.clickUsingLocator(getPage().locator(".q-table .q-tr:nth-child(1) #searchResults-sortColumn-iconBtn:nth-child(1) .q-icon"));
                commonPage.handleWait(1000);
                isMatched = false;
                String sortedPartsInventID = "";
                sizeOfDisplayID = getPage().locator(".q-table .q-tr .q-td:nth-child(1)  .table-data").count();
                for (int i = 1; i < sizeOfDisplayID; i++) {
                    sortedPartsInventID = getPage().locator(".q-table .q-tr:nth-child(" + i + ") .q-td:nth-child(1)  .table-data").innerText();
                    if (sortedPartsInventID.equalsIgnoreCase(partId.get())) {
                        logger.info("Sorted Parts Invent ID " + sortedPartsInventID + " from landing page is matched with the created Parts Invent ID " + partId.get());
                        isMatched = true;
                        break;
                    }
                }
                if (!isMatched) {
                    Assert.fail("Sorted Parts Invent ID " + sortedPartsInventID + " from landing page is not matched with the created Parts Invent ID " + partId.get());
                }
                break;
            case "My Inspections":
                commonPage.handleWait(1000);
                commonPage.clickUsingLocator(getPage().locator(".q-table .q-tr:nth-child(1) #searchResults-sortColumn-iconBtn:nth-child(1) .q-icon"));
                commonPage.handleWait(1000);
                getPage().locator(".q-table .q-tr:nth-child(1) .q-td:nth-child(1)  .table-data").waitFor(new Locator.WaitForOptions().setTimeout(5000).setState(WaitForSelectorState.VISIBLE));
                commonPage.clickUsingLocator(getPage().locator(".q-table .q-tr:nth-child(1) #searchResults-sortColumn-iconBtn:nth-child(1) .q-icon"));
                commonPage.handleWait(1000);
                isMatched = false;
                String sortedInspectionID = "";
                sizeOfDisplayID = getPage().locator(".q-table .q-tr .q-td:nth-child(1)  .table-data").count();
                for (int i = 1; i < sizeOfDisplayID; i++) {
                    sortedInspectionID = getPage().locator(".q-table .q-tr:nth-child(" + i + ") .q-td:nth-child(1)  .table-data").innerText();
                    if (sortedInspectionID.equalsIgnoreCase(inspectionId.get())) {
                        logger.info("Sorted Inspection ID " + sortedInspectionID + " from landing page is matched with the created Inspection ID " + inspectionId.get());
                        isMatched = true;
                        break;
                    }
                }
                if (!isMatched) {
                    Assert.fail("Sorted Inspection ID " + sortedInspectionID + " from landing page is not matched with the created Inspection ID " + inspectionId.get());
                }
                break;
            case "My Premises":
                commonPage.handleWait(500);
                commonPage.clickUsingLocator(getPage().locator(".q-table .q-tr:nth-child(1) #searchResults-sortColumn-iconBtn:nth-child(1) .q-icon"));
                commonPage.handleWait(1000);
                getPage().locator(".q-table .q-tr:nth-child(1) .q-td:nth-child(1)  .table-data").waitFor(new Locator.WaitForOptions().setTimeout(5000).setState(WaitForSelectorState.VISIBLE));
                commonPage.clickUsingLocator(getPage().locator(".q-table .q-tr:nth-child(1) #searchResults-sortColumn-iconBtn:nth-child(1) .q-icon"));
                commonPage.handleWait(1000);
                isMatched = false;
                String sortedPremisesID = "";
                sizeOfDisplayID = getPage().locator(".q-table .q-tr .q-td:nth-child(1)  .table-data").count();
                for (int i = 1; i < sizeOfDisplayID; i++) {
                    sortedPremisesID = getPage().locator(".q-table .q-tr:nth-child(" + i + ") .q-td:nth-child(1)  .table-data").innerText();
                    if (sortedPremisesID.equalsIgnoreCase(premiseId.get())) {
                        logger.info("Sorted Premises ID " + sortedPremisesID + " from landing page is matched with the created Premises ID " + premiseId.get());
                        isMatched = true;
                        break;
                    }
                }
                if (!isMatched) {
                    Assert.fail("Sorted Premises ID " + sortedPremisesID + " from landing page is not matched with the created Premises ID " + premiseId.get());
                }
                break;
        }
    }
}