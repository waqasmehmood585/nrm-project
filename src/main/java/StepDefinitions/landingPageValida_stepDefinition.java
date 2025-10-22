package StepDefinitions;

import io.cucumber.java.en.Then;
import pageObjectModels.RequestsPageObject;
import pageObjectModels.landingPageValidatePageObject;

public class landingPageValida_stepDefinition {
    Common_stepDefinition commonStepDefinition = new Common_stepDefinition();
    landingPageValidatePageObject landingPageValidateObject = new landingPageValidatePageObject();

    @Then("User sort the data for {string} on the Landing Page")
    public void userSortTheDataForOnTheLandingPage(String tabName) {
        landingPageValidateObject.sortingOfDataOnLandingPages(tabName);
    }
}