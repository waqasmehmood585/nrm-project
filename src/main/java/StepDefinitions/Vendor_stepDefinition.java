package StepDefinitions;

import PageFactory.PWFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import pageObjectModels.VendorPageObject;

public class Vendor_stepDefinition extends PWFactory {
    public VendorPageObject vendorPageObject = new VendorPageObject();

    @Then("User click on Create Vendor button")
    public void userClickOnCreateVendorButton() {
        vendorPageObject.createVendorBtn();
    }

    @Then("User add information for Create Vendor as {string}")
    public void userAddInformationForCreateVendorAs(String name, DataTable dt) {
        vendorPageObject.createVendor(name, dt);
    }

    @Then("user enters the other field values of Vendors")
    public void userEntersTheOtherFieldValuesOfVendors(DataTable dt) {
        vendorPageObject.vendorDetail(dt);
    }

    @Then("user click on create contact Button")
    public void userClickOnCreateContactButton() {
        vendorPageObject.createVendorContact();
    }

    @Then("user fill Contact form on Vendor Definition page")
    public void userFillContactFormOnVendorDefinitionPage(DataTable dt) {
        vendorPageObject.vendorContactDetail(dt);
    }

    @Then("User click on Create Contact button for Vendor")
    public void userClickOnCreateContactButtonForVendor() {
        vendorPageObject.createVendorContactBtn();
    }

    @Then("User Click on Documents and Upload a file to Vendor")
    public void userClickOnDocumentsAndUploadAFileToVendor(DataTable dt) {
        vendorPageObject.uploadDocumentOnVendor(dt);
    }
}