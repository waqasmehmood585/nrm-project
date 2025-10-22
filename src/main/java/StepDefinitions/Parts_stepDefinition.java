package StepDefinitions;

import PageFactory.PWFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import pageObjectModels.CommonPageObject;
import pageObjectModels.PartsPageObject;

public class Parts_stepDefinition extends PWFactory {
    PartsPageObject partsPageObject = new PartsPageObject();

    @Then("User click on create Parts & Inventory button")
    public void user_click_on_create_parts_inventory_button() {
        partsPageObject.createPartsBtn();
    }

    @Then("User add information for Create Asset Part as {string}")
    public void userAddInformationForCreateAssetPart(String Name, DataTable dt) {
        partsPageObject.createAssetPart(Name, dt);
    }

    @Then("user enters the other field values of Parts & Inventory")
    public void userEntersTheOtherFieldValuesOfPartsInventory(DataTable dt) {
        partsPageObject.partsDetail(dt);
    }

    @Then("User click on Comments on {string} to add comment {string}")
    public void userClickOnCommentsToAddComment(String entity, String comment) {
        partsPageObject.addingComment(entity, comment);
    }

    @Then("User Click on Vendors on {string} and Attach a Vendor {string}")
    public void userClickOnVendorsToAttachVednor(String entity, String vendor) {
        partsPageObject.attachVendor(entity, vendor);
    }

    @Then("User Click on Documents and Upload a file to {string}")
    public void userClickOnDocumentAndUploadFile(String entity) {
        partsPageObject.documentUpload(entity);
    }
}