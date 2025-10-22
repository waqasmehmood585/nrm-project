package pageObjectModels;

import PageFactory.PWFactory;
import PageFactory.constant;
import com.microsoft.playwright.Locator;
import locators.LocatorsMap;
import io.cucumber.datatable.DataTable;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class InspectionPageObject extends PWFactory {
    public CommonPageObject commonPage = new CommonPageObject();
    public LocatorsMap locators = new LocatorsMap();

    public InspectionPageObject() {
        logger.info("User is on inspection Page!!!!");
    }

    public void fillInspectionForm(String inspecName, DataTable dt) {
        logger.info("User is going to fill the create popup form");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        commonPage.waitForVisibility("#pageActionContextMenuAddInspectionBtn");
        commonPage.clickUsingLocator(getPage().locator("#pageActionContextMenuAddInspectionBtn"));
        commonPage.fillUsingLocator(getPage().locator(locators.locatorsPath.get("Name")), inspecName + " - " + constant.getTodaysDate());
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
                commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("createInsp")));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void fillDefinitionForm(DataTable dt) {
        logger.info("User is going to fill the Definition form of Inspection created");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            try {
                commonPage.waitForVisibility("[aria-label='Display ID']");
                getPage().locator("[role='listitem']:nth-child(1) .text-body1").waitFor(new Locator.WaitForOptions().setTimeout(5000));
                String inspectionId = getPage().locator("[role='listitem']:nth-child(1) .text-body1").innerText();
                PWFactory.inspectionId.set(inspectionId);
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void attachingItemInspection(String entity, String name, String area, DataTable dt) {
        try {
            String tabLocator = "";
            switch (entity) {
                case "Inspections":
                    tabLocator = ".q-tab#inspectionDetailsInspectionItemListTab";
                    break;
                default:
                    System.out.println("Unknown Entity");
            }
            commonPage.getPage().waitForSelector(tabLocator).click();
            commonPage.clickUsingLocator(getPage().locator(".q-table__bottom #addInspectionItemBtn"));
            commonPage.waitForVisibility("#addInspectionItemDialogInspectionAreaDropdown");
            List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
            if (inputTable.size() > 0) {
                commonPage.fillUsingLocator(getPage().locator("#addInspectionItemDialogNameInput"), name + constant.getTodaysDate());
                commonPage.fillUsingLocator(getPage().locator("#addInspectionItemDialogInspectionAreaDropdown"), area);
                getPage().keyboard().press("Enter");
                commonPage.writeDataToFields(inputTable.get(0));
            }
            commonPage.clickUsingLocator(getPage().locator("#addInspectionItemDialogCreateBtn"));
            commonPage.waitForVisibility("#q-app .q-table__bottom .q-table__control:nth-child(3) span.q-table__bottom-item");
            String records = getPage().locator("#q-app .q-table__bottom .q-table__control:nth-child(3) span.q-table__bottom-item").innerText();
            int recordAfterCreate = Integer.parseInt(records.substring(records.indexOf("f") + 2));
            if (recordAfterCreate == 0) {
                Assert.fail("User is unable to create the inspection item");
            } else {
                logger.info("Inspection item created records is " + recordAfterCreate);
            }
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }
}