package StepDefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import pageObjectModels.RequestsPageObject;

public class Requests_stepDefinition {
    RequestsPageObject requestsPageObject = new RequestsPageObject();

    @Then("User click on create Requests button")
    public void userClickOnCreateRequestsButton() {
        requestsPageObject.createRequestsBtn();
    }

    @Then("User add information for Create Request as {string}")
    public void userAddInfoForCreateRequest(String reqName, DataTable dt) {
        requestsPageObject.createNewRequest(reqName, dt);
    }

    @Then("User enters the other field values of Request")
    public void userEnterRequestInfo(DataTable dt) {
        requestsPageObject.requestDetail(dt);
    }

    @Then("User Click on WorkOrders Tab in {string} to attach a WorkOrder")
    public void userClickOnWorkOrdersTabInToAttachAWorkOrder(String entity) {
        requestsPageObject.clickOnWorkOrderTabAndAttachWO(entity);
    }

    @Then("User select the existing Asset and Premises at Request level")
    public void userSelectTheExistingAssetAndPremisesAtRequestLevel() {
        requestsPageObject.selectingExistingAssetAndPremise();
    }
}