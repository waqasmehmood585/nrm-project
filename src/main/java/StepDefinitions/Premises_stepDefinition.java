package StepDefinitions;

import PageFactory.PWFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import pageObjectModels.CommonPageObject;
import pageObjectModels.PremisesPageObject;

public class Premises_stepDefinition extends PWFactory {
    PremisesPageObject premisesPageObject = new PremisesPageObject();

    @Then("User click on Create Premises button")
    public void userClickOnCreatePremisesButton() {
        premisesPageObject.creatingPremise();
    }

    @Then("User click on dropdown to select {string}")
    public void userClickOnDropdownToSelect(String dropdownOption) {
        premisesPageObject.dropdownForCreatingNewPremise(dropdownOption);
    }

    @Then("User fill the form of Premises from blank as {string}")
    public void userFillTheFormOfPremisesFromBlank(String Name, DataTable dt) {
        premisesPageObject.createPremiseForm(Name, dt);
    }

    @Then("User click on {string} button to save the form fields")
    public void userClickOnButtonToSaveTheFormFields(String createBtn) {
        premisesPageObject.clickOnCreateBtn(createBtn);
    }

    @Then("User click on Budget tab")
    public void userClickOnBudgetTab() {
        premisesPageObject.clickOnBudgetTab();
    }

    @Then("User click on Add Budget button to fill the New Budget form")
    public void userClickOnAddBudgetButtonToFillTheNewBudgetForm(DataTable dt) {
        premisesPageObject.addBudgetInformation(dt);
    }

    @Then("User click on Create button to save the Budget fields")
    public void userClickOnCreateButtonToSaveTheBudgetFields() {
        premisesPageObject.saveBudgetFields();
    }

    @Then("User verify the Budget usage {double} and remaining budget {double}")
    public void userVerifyTheBudgetUsageAndRemainingBudget(double usage, double remaining) {
        premisesPageObject.verifyUsageAndRemainingBudget(usage, remaining);
    }

    @Then("User select the existing {string} from dropdown")
    public void userSelectTheExistingFromDropdown(String entityType) {
        premisesPageObject.selectingExistingEntityRecord(entityType);
    }

    @Then("User select the Manager and description for NLM premise")
    public void userSelectTheManagerAndDescriptionForNLMPremise(DataTable dt) {
        premisesPageObject.selectNLMPremiseManagerAndDescription(dt);
    }

    @Then("User click on Vendor Tab and Attach Vendor to Premise")
    public void userClickOnVendorTabAndAttachVendorToPremise() {
        premisesPageObject.ClickOnVendorTabAndAttachVendor();
    }

    @Then("User save the Facility Name at My Premises")
    public void userSaveTheFacilityNameAtMyPremises() {
        premisesPageObject.savingFacilityName();
    }

    @Then("User fill the form of My premise from existing NLA")
    public void userFillTheFormOfMyPremiseFromExistingNLA(DataTable dt) {
        premisesPageObject.fillingFormOfMyPremiseExistingNLA(dt);
    }


    @Then("User select the Premise dropdown as NLM Premise Name of {string}")
    public void userSelectThePremiseDropdownAsNLMPremiseNameOf(String entityName) {
        premisesPageObject.attachingNLMPremiseName(entityName);
    }
}