package StepDefinitions;

import PageFactory.PWFactory;
import io.cucumber.java.en.Then;
import pageObjectModels.CommonPageObject;
import pageObjectModels.HamburgerPageObject;

public class Hamburger_StepDefinition extends PWFactory {
    public CommonPageObject commonPage = new CommonPageObject();
    public HamburgerPageObject hamburgerPageObject = new HamburgerPageObject();

    @Then("Open Hamburger menu & Click On {string}-->{string}-->{string}")
    public void openHamburgerMenuClickOn(String mainOption, String subOption, String Option) {
        hamburgerPageObject.openHamburgerMenuAndClickOnOptions(mainOption, subOption, Option);
    }
}