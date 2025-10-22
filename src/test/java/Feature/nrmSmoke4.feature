@Smoketest
Feature: Project Creation

  Background:
    And Read TC Information
      | tcID    | tcCategory | tcTitle                                                         | tcFixVersion | tcCustomer |
      | NRM-948 | Smoke      | Verify that User can create Premise form NLM and Asset from NLA | None         | N/A        |

  Scenario Outline: Project Creation

    Given User Acess "cockpit" Page
    And User Enter Login Credentials for "COCKPIT" and Click Login
    Given User Acess "NRM" Page
    Then Open Hamburger menu & Click On "My Premises"-->""-->""
    Then User click on Create Premises button
    Then User click on dropdown to select "Link to existing NLM premises"
    Then User select the existing "NLM Premise" from dropdown
    Then User click on "Create My Premise" button to save the form fields
    Then User select the Manager and description for NLM premise
      | NLM Manager            | NLM Description |
      | super.admin@nakisa.com | SmokeTest       |
    Then User click on Budget tab
    Then User click on Add Budget button to fill the New Budget form
      | Budget Type     | Total | Start Date | End Date   |
      | Facility Budget | 4500  | 2025-01-01 | 2025-12-31 |
    Then User click on Create button to save the Budget fields
    Then Open Hamburger menu & Click On "Directories"-->"Assets"-->""
    Then User click on create Asset button
    Then User click on Asset dropdown to select "Link to existing NLA asset"
    Then User add information for NLA Asset and select Asset
      | Asset System | Asset Company |
      | FINQ8S-300   | 1000          |
    Then User click on "Create Asset" button to save the form fields
    Then user enters the other field values of Asset
      | AssetDescription | AssetPremises Dropdown | Asset Category | Asset Location | Model | Manufacturer | AssetSerial Number | Active Teams Dropdown | AssetAssignee          | Asset Cost | End of Life | acquisition Date |
      | Smoke test       | <testCaseNumber>       | Appliances     | Montreal       | 520AB | Honda        | 321567             | Safety Team           | super.admin@nakisa.com | 10000      | 2027-12-31  | 2024-01-01       |
    Then User Change the DownTime "Online" and Asset Status "Ready"
    Then User Click on Vendors on "Asset" and Attach a Vendor "Nakisa Contractor"
    Then User Click on Documents and Upload a file to "Asset"
    Then User click on Comments on "Asset" to add comment "Test Comment"


    Examples:
      | testCaseNumber |
      | RMSmoke        |