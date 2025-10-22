package StepDefinitions;

import java.util.List;
import java.util.Map;

import PageFactory.PWFactory;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import pageObjectModels.CommonPageObject;

public class Common_stepDefinition extends PWFactory {
    public CommonPageObject commonPage = new CommonPageObject();

    @And("Read TC Information")
    public void read_tc_information(DataTable dt) {
        commonPage.readTcInfo(dt);
    }

    @And("User Wait till {string} item is Visible")
    public void User_Wait_till_item_is_Visible(String itemToWaitFor) {
        commonPage.waitForItemToVisible(itemToWaitFor);
    }

    public void getPageURL() {
        commonPage.getPageURL();
    }


    public void getPageTitle() {
        commonPage.getPageTitle();
    }

    @Given("User Acess {string} Page")
    public void user_acess_ngp_page(String pageURL) {
        commonPage.pageNavigate(pageURL);
    }

    @And("User switch to {string} section")
    public void user_switch_to_section(String itemName) {
        commonPage.switchSection(itemName);
    }

    @Then("User click on {string} button")
    public void user_click_on_button(String itemName) throws Throwable {
        commonPage.clickFunction(itemName);
    }

    @Then("User enter data on required fields")
    public void user_enter_data_on_required_fields(DataTable dt) throws Throwable {
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            commonPage.writeDataToFields(inputTable.get(0));
        }
    }

    @Then("User click on {string} button and wait for {string} message")
    public void user_click_on_button_and_wait_for_message(String itemName, String messageType, DataTable dt) throws Throwable {
        commonPage.clickFunction(itemName);
        commonPage.validateMessage(messageType, dt);
    }
}