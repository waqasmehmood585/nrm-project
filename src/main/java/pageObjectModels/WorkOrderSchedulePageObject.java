package pageObjectModels;

import PageFactory.PWFactory;
import PageFactory.constant;
import io.cucumber.datatable.DataTable;
import locators.LocatorsMap;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class WorkOrderSchedulePageObject extends PWFactory {
    public CommonPageObject commonPage = new CommonPageObject();
    public LocatorsMap locators = new LocatorsMap();

    public WorkOrderSchedulePageObject() {
        System.out.println("User is on Work Orders Schedule Page!!!!");
    }

    public void createWorkOrderScheduleBtn() {
        logger.info("User is creating the WorkOrder Schedule by clicking on Create Button");
        try {
            commonPage.clickFunction("createWorkOrderSchedule");
            commonPage.waitForVisibility(".q-dialog .q-card");
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void createNewWorkOrderSchedule(String name, DataTable dt) {
        logger.info("user is filling Information to Create New Work Order Schedule!!");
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

    public void AddRecurringWorkOrderSettings(DataTable dt) {
        logger.info("user is filling Information in Recurring Work Order Settings !!");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void CreateRecurringWorkOrderAndOpenFirstWorkOrder() {
        commonPage.clickUsingLocator(getPage().locator("#recurringWorkOrderScheduleSettingsCreateWorkOrdersBtn"));
        commonPage.waitForLocatorToVisible(getPage().locator("#recurringWorkOrdersExpansionItem .q-table__middle tbody .q-tr:nth-child(1)"));
        String TotalWOSString = getPage().waitForSelector(".q-card .justify-end .q-table__control:nth-child(3) .q-table__bottom-item").textContent();
        int WOSRecord = Integer.parseInt(TotalWOSString.substring(TotalWOSString.indexOf("f") + 2));
        System.out.println(WOSRecord);
        if (!(WOSRecord == 7)) {
            Assert.fail("Searched Vendor Records not matched to 7");
        }
        logger.info("7 record matched");
        commonPage.clickUsingLocator(getPage().locator("#recurringWorkOrdersExpansionItem .q-table__middle tbody .q-tr:nth-child(1)"));
        commonPage.waitForVisibility(".q-panel .q-card .q-scrollarea");
    }
}