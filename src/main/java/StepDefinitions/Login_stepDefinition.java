package StepDefinitions;

import PageFactory.PWFactory;
import PageFactory.constant;
import io.cucumber.java.en.And;
import pageObjectModels.CommonPageObject;
import pageObjectModels.LoginTest;

public class Login_stepDefinition extends PWFactory {
    public LoginTest loginPage = new LoginTest();
    public CommonPageObject commonPage = new CommonPageObject();

    @And("User Enter Login Credentials for {string} and Click Login")
    public void user_enter_login_credentials_and_click_login(String appType) throws Throwable {
        if (constant.runOnNCP) {
            loginPage.secret(appType);
        }
    }
}