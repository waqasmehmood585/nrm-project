package locators;

import java.util.HashMap;
import java.util.Map;

public class LocatorsMap {

    public Map<String, String> locatorsPath = new HashMap<String, String>() {
        /**
         *
         */
        private static final long serialVersionUID = 1L;

        {
            put("accessToken", "body textarea[name='accessToken']");
            put("localLogin", "body form input[value=Login]");
            put("userName", "input[id=username]");
            put("password", "input[id=password]");
            put("loginBtn", "input[name=login]");
            put("pageSection", "css=.q-item__section--main");
            //Premises selectors
            put("waitForSpinner", ".q-spinner-mat");
            put("hamburgerMenu", "#mainMenuBtn");
            put("MyPremises", "#myPremisesItem");
            put("Create Premises", "#pageActionContextMenuAddPremisesBtn");
            put("PremiseDescription", ".q-form .q-col-gutter-md .q-field__control-container textarea");
            put("cratePremiseDropdown", "#newPremisesOptionDropdown");
            put("Manager", ".q-form .q-pt-md label.q-select--single");
            put("Location Address", ".q-form .q-col-gutter-md label.my-error [aria-label='Location Address']");
            put("formCreatePremise", "#createPremisesBtn");
            put("uploadImage", "#premisesUploadImageBtn");
            put("budgetTab", "#premisesDetailsBudgetTab");
            put("addBudget", ".q-table__bottom .q-btn");
            put("Budget Type", ".q-form .q-col-gutter-md label.q-select--single");
            put("Total", ".q-card .q-form .q-col-gutter-md label [aria-label='Total']");
            put("Start Date", ".q-form .q-col-gutter-md label.q-field [aria-label='Start Date']");
            put("End Date", ".q-form .q-col-gutter-md label.q-field [aria-label='End Date']");
            put("saveBudget", ".q-card__actions .q-btn[type='submit']");
            put("NLM Manager", "#premisesDetailsDefinitionExpansionItem .q-expansion-item__content .row:nth-child(3).q-select");
            put("NLM Description", "#premisesDefinitionDescriptionInput");
            put("Existing Premise Manager", ".q-select [aria-label='Manager']");
            put("Existing Premise Description", "#premisesDefinitionDescriptionInput");
            //Parts Selectors
            put("createParts", "#pageActionContextMenuAddAssetPartBtn");
            put("Part Name", "#assetPartNameInput");
            put("Part Type", ".q-form .q-col-gutter-md label.q-select--single");
            put("formCreateParts", "#createPartBtn");
            put("Unit Cost", "#partDefinitionUnitCostInput");
            put("Quantity on Hand", ".q-field input[aria-label='Quantity On Hand']");
            put("ReOrder Point", ".q-field input[aria-label='Re-Order Point']");
            put("Premises Dropdown", ".q-pa-sm:nth-child(8) label.q-select--single#part-premise");
            put("Parts Model", ".q-field input[name='partDefinitionModelInput']#partDefinitionModelInput");
            put("Serial Number", ".q-field--labeled .q-field__inner input[name='partDefinitionSerialNumberInput']");
            put("Parts Material", ".q-field input[aria-label='Material']");
            put("Parts Color", ".q-field input[aria-label='Color']");
            put("Parts Size", ".q-field input[aria-label='Size']");
            put("Owner", ".q-pa-sm:nth-child(14) label.q-select--single#part-owner");
            put("commentsTab", ".q-tab#partDetailsCommentsTab");
            put("commentBtn", "#commentsCommentBtn");
            put("vendorsTab", ".q-tab#partDetailsVendorsTab");
            put("vendorAttachBtn", ".q-table__container #attachVendorsBtn");
            put("finalVendorAttachBtn", "#attachVendorsDialogAttachBtn");
            put("documentAttachBtn", ".q-table__container #attachDocumentsBtn");
            put("documentName", "#attachDocumentsDialogNameInput");
            put("documentDescription", "#attachDocumentsDialogDescriptionInput");
            put("documentType", "#attachDocumentsDialogDocumentTypeDropdown .q-select__focus-target");
            put("documentFile", ".q-field__input#attachDocumentsDialogUploadFiletBtn");
            put("saveAttachFile", "#attachDocumentsDialogSaveBtn");
            //Assets Selectors
            put("createAssets", "#pageActionContextMenuAddAssetBtn");
            put("crateAssetDropdown", "#newAssetOptionDropdown");
            put("Name", "input[aria-label=Name]");
            put("Acquisition Date", "#assetAcquisitionDate");
            put("Asset Categories", "#assetCategoriesDropdown");
            put("formCreateAssets", ".q-card__actions #createAssetBtn");
            put("AssetDescription", "#assetDefinitionDescriptionInput");
            put("Importance", ".q-page-container .q-splitter .row label.q-select .q-field__inner .col #assetDefinitionImportanceDropdown");
            put("AssetPremises Dropdown", "label.q-select--single#asset-premise");
            put("Asset Location", "#assetDefinitionLocationInput");

            //
            put("Model", "#assetDefinitionModelInput");
            put("Manufacturer", "#assetDefinitionManufacturerInput");
            put("AssetSerial Number", "#assetDefinitionSerialNumberInput");
            put("Active Teams Dropdown", "#asset-internal-teams");
            put("AssetAssignee", "label.q-select--multiple#asset-assignee");
            put("Asset Cost", "#assetDefinitionCostInput");
            put("End of Life", "#assetDefinitionEndOfLifeDate");
            put("Acquisition Date2", ".q-field[for='assetDefinitionAcquisitionDate']");
            put("DownTimeStatus", ".items-center .q-chip.q-chip-select-square-border");
            put("AssetStatus", ".q-chip.q-chip-select-round-border#asdasd");
            put("dtDropdown", ".q-position-engine");
            put("assetOnline", ".q-position-engine .q-item--clickable");
            put("partsDialogAttachBtn", "#attachPartsDialogAttachBtn");
            put("acquisition Date", "#assetDefinitionAcquisitionDate");
            put("Asset System", "#erp-system");
            put("Asset Company", "#company");
            put("Asset Category", "#assetDetailsDefinitionExpansionItem .q-px-sm label:nth-child(5).q-select--multiple");
            put("erpSystem", "#erp-system-input");
            put("company", "#companyDropdown [aria-label='Company']");
            //Work Orders Selectors
            put("createWorkOrder", "#pageActionContextMenuAddWorkOrderBtn");
            put("woOrderDate", "label.q-field #orderDate");
            put("Priority", ".q-form .q-col-gutter-md .col-12:nth-child(10) .q-select--single");
            put("woMainAsset", ".q-form .q-col-gutter-md label.q-select--single#main-asset");
            put("formCreateWorkOrder", "#createWorkOrderBtn");
            put("woDescription", "#workOrderDefinitionDescriptionInput");
            put("Work Type", "#workOrderDefinitionWorkTypeDropdown [aria-label='Work Type']");
            put("woTeams", "#work-order-internal-teams");
            put("WorkOrderAssignee", "#work-order-assignee");
            put("woStatus", "#workOrderDetailsDefinitionExpansionItem label.q-select--single:nth-child(3)");
            put("woLocation", ".q-field #workOrderDefinitionLocationInput");
            put("Inspection", "#workOrderDefinitionInspectionDropdown [aria-label='Inspection']");
            put("Wopriority", "#workOrderDefinitionPriorityDropdown  [aria-label='Priority']");
            put("Order Date", ".q-field #workOrderDefinitionOrderDate");
            put("woStart Date", ".q-field #workOrderDefinitionStartDate");
            put("woEnd Date", ".q-field #workOrderDefinitionEndDate");
            put("woDue Date", ".q-field #workOrderDefinitionDueDate");
            put("woStart Time", ".q-field [aria-label='Start Time']");
            put("woEnd Time", ".q-field [aria-label='End Time']");
            put("Internal Cost", "#workOrderDefinitionFinalCostInput");
            put("Invoice Date", "#invoiceDate");
            put("Job Description", "[aria-label='Job Description']");
            put("Labor", "[aria-label='Labor ($/h)']");
            put("Materials", "[aria-label='Materials ($)']");
            put("Time", "[aria-label='Time (hrs)']");
            put("Tax", "[aria-label='Tax(%)']");
            put("InvoiceStatus", ".q-chip .q-field__native .q-select__focus-target");
            put("woVendor", "#work-order-vendor");
            put("woPremise", "#workOrderDefinitionPremisesDropdown [aria-label='Premises']");
            //Requests Selectors
            put("createRequests", "#pageActionContextMenuAddRequestBtn");
            put("ReqPriority", ".q-form .q-col-gutter-md .col-12:nth-child(10) .q-select--single");
            put("Request Category", ".q-form .q-col-gutter-md .col-12:nth-child(11) .q-select--single");
            put("formCreateRequest", "#createRequestBtn");
            put("Request MainAsset", ".q-select--single#request-main-asset");
            put("Request Premises", "label.q-select--single#request-premise");
            put("Request Location", "#requestDefinitionLocationInput");
            put("Req Teams", "#request-internal-teams");
            put("ReqAssignee", "#request-assignee");
            put("ReqStatus", "label.q-select--single:nth-child(3)");
            put("WorkOrderDialogAttachBtn", "#attachWorkOrderDialogAttachBtn");
            //Inspection Selectors
            put("Inspection Template", "#inspectionTemplateDropdown");
            put("Premises", "label.q-select--single#inspection-premise");
            put("Inspection Type", "[aria-label='Inspection Type']");
            put("Asset", "label.q-select--single#inspection-main-asset");
            put("createInsp", ".text-weight-bold:nth-child(2)");
            put("Inspection Description", "#inspectionDefinitionDescriptionInput");
            put("Inspection Condition", "[aria-label='Inspection Condition']");
            put("Inspection Category", "[aria-label='Inspection Category']");
            put("Inspection Teams", "label.q-select--multiple [aria-label='Teams']");
            put("Inspection Assignee", "label.q-select--multiple [aria-label='Assignee']");
            put("Due Date", "#inspectionDefinitionDueDate");
            put("Inspection Area", "#addInspectionItemDialogInspectionAreaDropdown");
            put("Activity", "#addInspectionItemDialogActivityInput");
            put("Condition", "[aria-label='Condition']");
            put("priority", ".q-field [aria-label='Priority']");
            put("Note", "#addInspectionItemDialogNoteInput");
            // Work Order Schedule Selectors
            put("createWorkOrderSchedule", "#pageActionContextMenuAddWorkOrderTemplateBtn");
            put("formCreateWorkOrderScheduleBtn", "#createWorkOrderScheduleBtn");
            put("RecurringStartDate", "#recurringWorkOrderScheduleSettingsStartDate");
            put("RecurringEndDate", "#recurringWorkOrderScheduleSettingsEndDate");
            put("RecurringPriority", "#recurringWorkOrderScheduleSettingsPriorityDropdown  [aria-label='Priority']");
            put("RecurringDueLengthMonth", "#recurringWorkOrderScheduleSettingsDueLengthMonthInput");
            put("RecurringDueLengthDays", "#recurringWorkOrderScheduleSettingsDueLengthDaysInput");
            //Vendor Selectors
            put("createVendor", "#pageActionContextMenuAddVendorBtn");
            put("Vendor Type", ".q-form .q-col-gutter-md label:nth-child(2)");
            put("Business Type", ".q-form .q-col-gutter-md label:nth-child(3)");
            put("formCreateVendorBtn", "#createVendorBtn");
            put("Vendor Status", ".q-field__inner [aria-label='Status']");
            put("Vendor Description", "#vendorDefinitionDescriptionInput");
            put("Vendor Address", "#premisesDefinitionLocationInput");
            put("Vendor Service Provided", "#vendorDefinitionServicesInput");
            put("Vendor Rate", "label.q-select--single:nth-child(9)");
            put("Contract End Date", "#vendorDefinitionContractEndDate");
            put("VendorOwner", "#part-owner");
            put("contactCreateBtn", ".q-table__container #contactCreateBtn");
            put("Contact Name", "#nameInput");
            put("Contact Designation", "#designationInput");
            put("Contact Phone", "#phoneInput");
            put("Contact Email", "#emailInput");
            put("createContactPopupBtn", ".q-dialog .q-card #contactCreateBtn");
            put("Document Status", "#attachDocumentsDialogDocumentStatusDropdown .q-select__focus-target");
        }
    };
}