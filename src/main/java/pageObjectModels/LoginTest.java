package pageObjectModels;

import PageFactory.PWFactory;
import locators.LocatorsMap;

public class LoginTest extends PWFactory {

    public CommonPageObject commonPage = new CommonPageObject();
    public LocatorsMap locators = new LocatorsMap();

    public LoginTest() {
        System.out.println("Control inside Login Page");
    }

    public void secret(String appType) throws Throwable {
        switch (appType) {
            case "NRM":
                commonPage.fillUsingLocator(getPage().locator(locators.locatorsPath.get("userName")), secreteProperties.getProperty("NRM_UN"));
                commonPage.fillUsingLocator(getPage().locator(locators.locatorsPath.get("password")), secreteProperties.getProperty("NRM_Pass"));
                commonPage.clickFunction("loginBtn");
                break;
            case "COCKPIT":
                commonPage.fillUsingLocator(getPage().locator(locators.locatorsPath.get("userName")), secreteProperties.getProperty("NRM_UN"));
                commonPage.fillUsingLocator(getPage().locator(locators.locatorsPath.get("password")), secreteProperties.getProperty("NRM_Pass"));
                commonPage.clickFunction("loginBtn");
                commonPage.waitForLocatorToVisible(getPage().locator("#app .application--wrap li:nth-child(1) table tbody tr:nth-child(20) td:nth-child( 3)"));
                commonPage.getStackInfo();
                break;
            case "nrmLocal":
                getPage().locator(locators.locatorsPath.get("accessToken")).clear();
                commonPage.fillUsingLocator(getPage().locator(locators.locatorsPath.get("accessToken")), secreteProperties.getProperty("accessToken"));
                commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("localLogin")));
        }
    }
}