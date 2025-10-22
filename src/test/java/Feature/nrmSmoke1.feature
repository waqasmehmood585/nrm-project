@Smoketest
Feature: Project Creation

  Background:
    And Read TC Information
      | tcID   | tcCategory | tcTitle                                                                                  | tcFixVersion | tcCustomer |
      | NRM-11 | Smoke      | Verify that User can create new Premise, Part, Asset, Work order, Request and Inspection | None         | N/A        |

  Scenario Outline: Project Creation

    Given User Acess "cockpit" Page
    And User Enter Login Credentials for "COCKPIT" and Click Login
    Given User Acess "NRM" Page
    Then Open Hamburger menu & Click On "My Premises"-->""-->""
    Then User click on Create Premises button
    Then User click on dropdown to select "Create from blank"
    Then User fill the form of Premises from blank as "RMSmoke"
      | Manager                     | Location Address | PremiseDescription |
      | mubashir.rafique@nakisa.com | Canada           | RMSmoke            |
    Then User click on "Create My Premise" button to save the form fields
    Then User click on Budget tab
    Then User click on Add Budget button to fill the New Budget form
      | Budget Type     | Total | Start Date | End Date   |
      | Facility Budget | 4500  | 2025-01-01 | 2025-12-31 |
    Then User click on Create button to save the Budget fields
    Then Open Hamburger menu & Click On "Directories"-->"Parts & Inventory"-->""
    Then User click on create Parts & Inventory button
    Then User add information for Create Asset Part as "RMSmoke"
      | Part Type |
      | Plumbing  |
    Then User click on "Create Asset Part" button to save the form fields
    Then user enters the other field values of Parts & Inventory
      | Unit Cost | Quantity on Hand | ReOrder Point | Premises Dropdown | Parts Model | Serial Number | Parts Material | Parts Color | Parts Size | Owner                       |
      | 45        | 45               | 10            | <testCaseNumber>  | 5420        | 520           | New            | Red         | 20         | mubashir.rafique@nakisa.com |
    Then User Click on Vendors on "Part" and Attach a Vendor "Nakisa Contractor"
    Then User Click on Documents and Upload a file to "Part"
    Then User click on Comments on "Part" to add comment "Test Comment"
    Then Open Hamburger menu & Click On ""-->"Assets"-->""
    Then User click on create Asset button
    Then User click on Asset dropdown to select "Create from blank"
    Then User add information for Create an Asset as "RMSmoke" with "Real Estate" Category
      | Acquisition Date |
      | 2025-02-01       |
    Then User click on "Create Asset" button to save the form fields
    Then user enters the other field values of Asset
      | AssetDescription | AssetPremises Dropdown | Asset Location | Model | Manufacturer | AssetSerial Number | Active Teams Dropdown | AssetAssignee               | Asset Cost | End of Life | acquisition Date |
      | Smoke test       | <testCaseNumber>       | Montreal       | 520AB | Honda        | 321567             | Safety Team           | mubashir.rafique@nakisa.com | 10000      | 2027-12-31  | 2024-01-01       |
    Then User Change the DownTime "Online" and Asset Status "Ready"
    Then User Click on Vendors on "Asset" and Attach a Vendor "Nakisa Contractor"
    Then User Click on Documents and Upload a file to "Asset"
    Then User click on Comments on "Asset" to add comment "Test Comment"
    Then User Click on PartsTab in "Asset" to attach a part
    Then Open Hamburger menu & Click On ""-->"Work Orders"-->""
    Then User click on create Work Orders button
    Then User add information for Create Work Order as "RMSmoke"
      | woOrderDate | Priority | woMainAsset      |
      | 2026-02-18  | Medium   | <testCaseNumber> |
    Then User click on "Create Work Order" button to save the form fields
    Then User enters the other field values of WorkOrder for "Reactive" Type
      | woDescription | woLocation | Wopriority | woTeams     | WorkOrderAssignee        | woStatus | Order Date | woStart Date | woEnd Date | woDue Date | woStart Time | woEnd Time | Internal Cost |
      | RMSmoke       | RmSmoke    | Low        | Safety Team | waqas.mehmood@nakisa.com | Closed   | 2025-01-01 | 2025-06-01   | 2025-06-01 | 2025-06-01 | 06:00        | 10:00      | 500.00        |
    Then User Click on PartsTab in "Work Order" to attach a part
    Then User Click on Documents and Upload a file to "Work Order"
    Then User click on Comments on "Work Order" to add comment "Test Comment"
    Then Open Hamburger menu & Click On ""-->"Requests"-->""
    Then User click on create Requests button
    Then User add information for Create Request as "RMSmoke"
      | ReqPriority | Request Category |
      | Medium      | Plumbing         |
    Then User click on "Create Request" button to save the form fields
    Then User enters the other field values of Request
      | Request MainAsset | Request Premises | Request Location | Req Teams   | ReqAssignee                 | ReqStatus |
      | <testCaseNumber>  | <testCaseNumber> | Montreal         | Safety Team | mubashir.rafique@nakisa.com | Closed    |
    Then User Click on WorkOrders Tab in "Request" to attach a WorkOrder
    Then User Click on Documents and Upload a file to "Request"
    Then User click on Comments on "Request" to add comment "Test Comment"
    Then Open Hamburger menu & Click On "Inspections"-->"Inspections"-->""
    Then User clicks on Create inspection button as "RMSmoke"
      | Inspection Template | Premises         | Inspection Type  | Asset            |
      | null                | <testCaseNumber> | Asset Inspection | <testCaseNumber> |
    Then User fills the Inspection definition form
      | Inspection Condition | Inspection Category | Inspection Teams | Inspection Assignee         | Due Date   | Inspection Description |
      | Good                 | Electrical          | Safety Team      | mubashir.rafique@nakisa.com | 2025-01-01 | <testCaseNumber>       |
    Then User Click on Inspection Tab in "Inspections" to attach inspection item with name "RMSmoke" and area "New Area"
      | Inspection Area | Activity     | Condition | priority | Note    |
      | New Area        | New Activity | Good      | High     | RMSmoke |

    Examples:
      | testCaseNumber |
      | RMSmoke        |