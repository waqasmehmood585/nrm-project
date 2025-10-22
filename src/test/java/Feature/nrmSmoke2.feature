@Smoketest
Feature: Project Creation

  Background:
    And Read TC Information
      | tcID    | tcCategory | tcTitle                                                                             | tcFixVersion | tcCustomer |
      | NRM-701 | Smoke      | Verify that Budget get's updated correctly When closed a workorder and a WO by WOS. | None         | N/A        |

  Scenario Outline: Project Creation
    Given User Acess "cockpit" Page
    And User Enter Login Credentials for "COCKPIT" and Click Login
    Given User Acess "NRM" Page
    Then Open Hamburger menu & Click On "My Premises"-->""-->""
    Then User click on Create Premises button
    Then User click on dropdown to select "Create from blank"
    Then User fill the form of Premises from blank as "RMSmoke2"
      | Manager                     | Location Address | PremiseDescription |
      | mubashir.rafique@nakisa.com | Canada           | RMSmoke            |
    Then User click on "Create My Premise" button to save the form fields
    Then User click on Budget tab
    Then User click on Add Budget button to fill the New Budget form
      | Budget Type     | Total | Start Date | End Date   |
      | Facility Budget | 5000  | 2025-01-01 | 2025-12-31 |
    Then User click on Create button to save the Budget fields
    Then Open Hamburger menu & Click On "Directories"-->"Assets"-->""
    Then User click on create Asset button
    Then User click on Asset dropdown to select "Create from blank"
    Then User add information for Create an Asset as "RMSmoke2" with "Real Estate" Category
      | Acquisition Date |
      | 2025-02-01       |
    Then User click on "Create Asset" button to save the form fields
    Then user enters the other field values of Asset
      | AssetDescription | AssetPremises Dropdown | Asset Location | Model | Manufacturer | AssetSerial Number | Active Teams Dropdown | AssetAssignee               | Asset Cost | End of Life | acquisition Date |
      | Smoke test       | <testCaseNumber>       | Montreal       | 520AB | Honda        | 321567             | Safety Team           | mubashir.rafique@nakisa.com | 10000      | 2027-12-31  | 2025-01-01       |
    Then User Change the DownTime "Online" and Asset Status "Ready"
    Then Open Hamburger menu & Click On "Directories"-->"Work Order Schedule"-->""
    Then User click on create Work Orders Schedule button
    Then User add information for Create Work Order Schedule as "RMSmoke2"
      | woMainAsset      |
      | <testCaseNumber> |
    Then User click on "Create Work Order Schedule" button to save the form fields
    Then User enters the other field values of WorkOrder for "Preventative" Type
      | woDescription | woLocation | Wopriority | woTeams     | WorkOrderAssignee        | woStart Time | woEnd Time |
      | RMSmoke       | RmSmoke    | Medium     | Safety Team | waqas.mehmood@nakisa.com | 06:00        | 09:00      |
    Then user add Recurring Work Order Settings in work order schedule
      | RecurringStartDate | RecurringEndDate | RecurringPriority | RecurringDueLengthMonth | RecurringDueLengthDays |
      | 2025-01-01         | 2027-05-31       | High              | 4                       | 15                     |
    Then User click on create Work Orders button and open first work order
    Then User click on Invoice Tab and Create an Invoice "RmSmokeInvoice"
      | Invoice Date | Job Description | Labor | Materials | Time | Tax  |
      | 2025-05-01   | Smoke Test      | 25    | 250       | 30   | 15.5 |
    Then User switch to Definition page of "Work Order"
    Then User enters the other field values of WorkOrder for "" Type
      | woDescription | woLocation | Wopriority | woTeams     | WorkOrderAssignee        | woDue Date | woStart Time | woEnd Time | Internal Cost | woStatus |
      | RMSmoke       | RmSmoke    | Low        | Safety Team | waqas.mehmood@nakisa.com | 2025-12-31 | 06:00        | 09:00      | 600.00        | Closed   |
    Then Open Hamburger menu & Click On ""-->"Work Orders"-->""
    Then User click on create Work Orders button
    Then User add information for Create Work Order as "RMSmoke2"
      | woOrderDate | Priority | woMainAsset      |
      | 2026-02-18  | Medium   | <testCaseNumber> |
    Then User click on "Create Work Order" button to save the form fields
    Then User click on Invoice Tab and Create an Invoice "RmSmokeInvoice"
      | Invoice Date | Job Description | Labor | Materials | Time | Tax  |
      | 2025-05-01   | Smoke Test      | 25    | 250       | 30   | 15.5 |
    Then User switch to Definition page of "Work Order"
    Then User enters the other field values of WorkOrder for "Reactive" Type
      | woDescription | woLocation | Wopriority | woTeams     | WorkOrderAssignee        | Order Date | woStart Date | woEnd Date | woDue Date | woStart Time | woEnd Time | Internal Cost | woStatus |
      | RMSmoke       | RmSmoke    | Low        | Safety Team | waqas.mehmood@nakisa.com | 2025-01-01 | 2025-06-01   | 2025-07-01 | 2025-07-01 | 23:00        | 03:00      | 600.00        | Closed   |
    Then User click on "Premise" Link to go there
    Then User click on Budget tab
    Then User verify the Budget usage 3510.00 and remaining budget 1490.00
    Examples:
      | testCaseNumber |
      | RMSmoke        |