package StepDefinitions;

import PageFactory.PWFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import pageObjectModels.InspectionPageObject;

public class Inspection_StepDefinition extends PWFactory {

    InspectionPageObject inspectionPageObject = new InspectionPageObject();

    @Then("User clicks on Create inspection button as {string}")
    public void user_clicks_on_create_inspection_button_as(String inspecName, DataTable dt) {
        inspectionPageObject.fillInspectionForm(inspecName, dt);
    }

    @Then("User fills the Inspection definition form")
    public void userFillsTheInspectionDefinitionForm(DataTable dt) {
        inspectionPageObject.fillDefinitionForm(dt);
    }


    @Then("User Click on Inspection Tab in {string} to attach inspection item with name {string} and area {string}")
    public void userClickOnInspectionTabInToAttachInspectionItemWithNameAndArea(String entity, String name, String area, DataTable dt) {
        inspectionPageObject.attachingItemInspection(entity, name, area, dt);
    }
}