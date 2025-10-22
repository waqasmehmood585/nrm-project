package StepDefinitions;

import PageFactory.PWFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import pageObjectModels.AssetsPageObject;
import pageObjectModels.CommonPageObject;

public class Assets_stepDefinition extends PWFactory {
    Common_stepDefinition commonStepDefinition = new Common_stepDefinition();
    AssetsPageObject assetsPageObject = new AssetsPageObject();
    CommonPageObject commonPageObject = new CommonPageObject();

    @Then("User click on create Asset button")
    public void userClickOnCreateAssetButton() {
        assetsPageObject.createAssetsBtn();
    }

    @Then("User click on Asset dropdown to select {string}")
    public void userClickOnAssetDropdownToSelect(String dropdownOption) {
        assetsPageObject.dropdownForCreatingNewAsset(dropdownOption);
    }

    @Then("User add information for Create an Asset as {string} with {string} Category")
    public void userAddInformationForCreateAnAsset(String Name, String Category, DataTable dt) {
        assetsPageObject.createNewAsset(Name, Category, dt);
    }

    @Then("user enters the other field values of Asset")
    public void userEntersOtherFieldValuesOfAsset(DataTable dt) {
        assetsPageObject.AddAssetDetail(dt);
    }

    @Then("User Change the DownTime {string} and Asset Status {string}")
    public void userChangeTheDownTimeAndAssetStatus(String DownTime, String AssetStatus) {
        assetsPageObject.ChangeDownTimeAndAssetStatus(DownTime, AssetStatus);
    }

    @Then("User Click on PartsTab in {string} to attach a part")
    public void userClickOnPartAndAttachPart(String entity) {
        assetsPageObject.ClickOnPartTabAndAttachPart(entity);

    }

    @Then("User add information for NLA Asset and select Asset")
    public void userAddInformationForNLAAssetAndSelectAsset(DataTable dt) {
        assetsPageObject.selectNLAAsset(dt);
    }


    @Then("User save the Asset Name in variable")
    public void userSaveTheAssetNameInVariable() {
        assetsPageObject.savingAssetName();
    }
}