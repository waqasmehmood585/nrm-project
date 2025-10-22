package StepDefinitions;

import PageFactory.PWFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import pageObjectModels.CommonPageObject;
import pageObjectModels.WorkOrdersPageObject;

public class WorkOrders_stepDefinition extends PWFactory {
    WorkOrdersPageObject workOrdersPageObject = new WorkOrdersPageObject();

    @Then("User click on create Work Orders button")
    public void userClickOnCreateWorkOrderButton() {
        workOrdersPageObject.createWorkOrderBtn();
    }

    @Then("User add information for Create Work Order as {string}")
    public void userAddInformationForCreateWorkOrder(String woName, DataTable dt) {
        workOrdersPageObject.createNewWorkOrder(woName, dt);
    }

    @Then("User enters the other field values of WorkOrder for {string} Type")
    public void userEntersTheOtherFieldValuesOfWorkOrderForType(String type, DataTable dt) {
        workOrdersPageObject.workOrderDetailWithType(type, dt);
    }

    @Then("User click on {string} Link to go there")
    public void userClickOnLinkAnGoThere(String entity) {
        workOrdersPageObject.clickOnLink(entity);
    }

    @Then("User click on Invoice Tab and Create an Invoice {string}")
    public void userClickOnInvoiceTabAndCreateAnInvoice(String Name, DataTable dt) {
        workOrdersPageObject.switchToInvoiceTabAnCreateInvoice(Name, dt);
    }

    @Then("User switch to Definition page of {string}")
    public void userSwitchToDefinitionPageOf(String entity) {
        workOrdersPageObject.switchToDefinitionTab(entity);
    }

    @Then("User select the existing Asset")
    public void userSelectTheExistingAsset() {
        workOrdersPageObject.selectingExistingAsset();
    }
}