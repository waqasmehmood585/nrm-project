Feature: Project Creation

  Background:
    And Read TC Information
      | tcID     | tcCategory | tcTitle                                                         | tcFixVersion | tcCustomer |
      | NRM-1071 | Smoke      | Verify that User can create Premise form NLM and Asset from NLA | None         | N/A        |

  Scenario Outline: Project Creation

    Given User Acess "cockpit" Page
    And User Enter Login Credentials for "COCKPIT" and Click Login
    Given User Acess "NRM" Page
    Then Open Hamburger menu & Click On "My Premises"-->""-->""
    Then User click on Create Premises button
    Then User click on dropdown to select "Link to existing NLM premises"
    Then User select the existing "NLM Premise" from dropdown
    Then User click on "Create My Premise" button to save the form fields
    Then User save the Facility Name at My Premises
    Then  User fill the form of My premise from existing NLA
      | Existing Premise Manager    | Existing Premise Description |
      | mubashir.rafique@nakisa.com | RMSmoke                      |
    Then Open Hamburger menu & Click On "Directories"-->"Parts & Inventory"-->""
    Then User click on create Parts & Inventory button
    Then User add information for Create Asset Part as "RMSmoke"
      | Part Type |
      | Plumbing  |
    Then User click on "Create Asset Part" button to save the form fields
    Then User select the Premise dropdown as NLM Premise Name of "Parts & Inventory"
    Then user enters the other field values of Parts & Inventory
      | Unit Cost | Quantity on Hand | ReOrder Point | Premises Dropdown | Parts Model | Serial Number | Parts Material | Parts Color | Parts Size | Owner                       |
      | 45        | 45               | 10            | null              | 5420        | 520           | New            | Red         | 20         | mubashir.rafique@nakisa.com |
    Then Open Hamburger menu & Click On ""-->"Assets"-->""
    Then User click on create Asset button
    Then User click on Asset dropdown to select "Link to existing NLA asset"
    Then User add information for NLA Asset and select Asset
      | Asset System | Asset Company |
      | FINQ8S-300   | 1000          |
    Then User click on "Create Asset" button to save the form fields
    Then User select the Premise dropdown as NLM Premise Name of "Asset"
    Then user enters the other field values of Asset
      | AssetDescription | Asset Category | AssetPremises Dropdown | Asset Location | Model | Manufacturer | AssetSerial Number | Active Teams Dropdown | AssetAssignee               | Asset Cost | End of Life | acquisition Date |
      | Smoke test       | Vehicle        | null                   | Montreal       | 520AB | Honda        | 321567             | Safety Team           | mubashir.rafique@nakisa.com | 10000      | 2027-12-31  | 2024-01-01       |
    Then User save the Asset Name in variable
    Then Open Hamburger menu & Click On ""-->"Work Orders"-->""
    Then User click on create Work Orders button
    Then User add information for Create Work Order as "RMSmoke"
      | woOrderDate | Priority |
      | 2026-02-18  | Medium   |
    Then User select the existing Asset
    Then User click on "Create Work Order" button to save the form fields
    Then User enters the other field values of WorkOrder for "Reactive" Type
      | woDescription | woLocation | Wopriority | woTeams     | WorkOrderAssignee        | woStatus | Order Date | woStart Date | woEnd Date | woDue Date | woStart Time | woEnd Time | Internal Cost |
      | RMSmoke       | RmSmoke    | Low        | Safety Team | waqas.mehmood@nakisa.com | Closed   | 2025-01-01 | 2025-06-01   | 2025-06-01 | 2025-06-01 | 06:00        | 10:00      | 500.00        |
    Then Open Hamburger menu & Click On ""-->"Requests"-->""
    Then User click on create Requests button
    Then User add information for Create Request as "RMSmoke"
      | ReqPriority | Request Category |
      | Medium      | Plumbing         |
    Then User click on "Create Request" button to save the form fields
    Then User enters the other field values of Request
      | Request MainAsset | Request Premises | Request Location | Req Teams   | ReqAssignee                 | ReqStatus |
      | null              | null             | Montreal         | Safety Team | mubashir.rafique@nakisa.com | Closed    |
    Then User select the existing Asset and Premises at Request level



    Examples:
      | testCaseNumber |
      | RMSmoke        |