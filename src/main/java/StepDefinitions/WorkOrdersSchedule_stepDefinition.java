package StepDefinitions;

import PageFactory.PWFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import pageObjectModels.WorkOrderSchedulePageObject;

public class WorkOrdersSchedule_stepDefinition extends PWFactory {
    WorkOrderSchedulePageObject workOrderSchedulePageObject = new WorkOrderSchedulePageObject();

    @Then("User click on create Work Orders Schedule button")
    public void userClickOnCreateWorkOrdersScheduleButton() {
        workOrderSchedulePageObject.createWorkOrderScheduleBtn();
    }

    @Then("User add information for Create Work Order Schedule as {string}")
    public void userAddInformationForCreateWorkOrderSchedule(String name, DataTable dt) {
        workOrderSchedulePageObject.createNewWorkOrderSchedule(name, dt);
    }

    @Then("user add Recurring Work Order Settings in work order schedule")
    public void userAddRecurringWorkOrderSettingsInWorkOrderSchedule(DataTable dt) {
        workOrderSchedulePageObject.AddRecurringWorkOrderSettings(dt);
    }

    @Then("User click on create Work Orders button and open first work order")
    public void userClickOnCreateWorkOrdersButtonAndOpenFirstWorkOrder() {
        workOrderSchedulePageObject.CreateRecurringWorkOrderAndOpenFirstWorkOrder();
    }
}