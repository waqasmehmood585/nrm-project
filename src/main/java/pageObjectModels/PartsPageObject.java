package pageObjectModels;

import PageFactory.PWFactory;
import PageFactory.constant;
import io.cucumber.datatable.DataTable;
import locators.LocatorsMap;
import org.testng.Assert;
import com.microsoft.playwright.Locator.SetInputFilesOptions;

import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

public class PartsPageObject extends PWFactory {

    public CommonPageObject commonPage = new CommonPageObject();
    public LocatorsMap locators = new LocatorsMap();

    public PartsPageObject() {
        System.out.println("User is on the Parts & Inventory Page!!!!!");
    }

    public void createPartsBtn() {
        logger.info("User is going to create the Parts by clicking on Create Button");
        try {
            commonPage.clickFunction("createParts");
            commonPage.waitForVisibility(" .q-dialog .q-card");
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void createAssetPart(String Name, DataTable dt) {
        logger.info("user is going to fill the Create Asset Part form");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        commonPage.fillUsingLocator(getPage().locator(locators.locatorsPath.get("Name")), Name + " - " + constant.getTodaysDate());
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void partsDetail(DataTable dt) {
        logger.info("Going to fill the other filed values of PartS&Inventory");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void addingComment(String entity, String comment) {
        logger.info("User is adding comment on  " + entity);
        String CommentTab = "";
        switch (entity) {
            case "Part":
                CommentTab = ".q-tab#partDetailsCommentsTab";
                break;
            case "Asset":
                CommentTab = ".q-tab#assetDetailsCommentsTab";
                break;
            case "Work Order":
                CommentTab = ".q-tab#workOrderDetailsCommentsTab";
                break;
            case "Request":
                CommentTab = ".q-tab#requestDetailsCommentsTab";
                break;
            case "Vendor":
                CommentTab = ".q-tab#vendorDetailsCommentsTab";
                break;
            default:
                System.out.println("Unknown Entity");
        }
        commonPage.waitForVisibility(CommentTab);
        commonPage.getPage().waitForSelector(CommentTab).click();
        commonPage.waitForItemToVisible("commentBtn");
        commonPage.fillUsingLocator(getPage().locator("#commentsMessageInput"), comment);
        commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("commentBtn")));
        commonPage.waitForVisibility(".q-tab-panels .card .commentBox");
        if (!getPage().locator(".q-tab-panels .card .commentBox").isVisible()) {
            Assert.fail("User is not able to add a comment for Parts and Inventory!!!");
        } else {
            logger.info("Comment has been successfully added for " + entity + "!!!");
        }
    }

    public void attachVendor(String entity, String vendor) {
        logger.info("User is attaching Vendors to " + entity);
        String VednorTab = "";
        switch (entity) {
            case "Part":
                VednorTab = ".q-tab#partDetailsVendorsTab";
                break;
            case "Asset":
                VednorTab = ".q-tab#assetDetailsVendorsTab";
                break;
            default:
                System.out.println("Unknown Entity");
        }
        commonPage.waitForVisibility(VednorTab);
        commonPage.getPage().waitForSelector(VednorTab).click();
        commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("vendorAttachBtn")));
        if (vendor == "") {
            commonPage.fillUsingLocator(getPage().locator("#attachVendorsDialogDisplayIdFilter"), vendorId.get());
        } else {
            commonPage.fillUsingLocator(getPage().locator("#attachVendorsDialogNameFilter"), vendor);
        }
        getPage().waitForTimeout(1000);
        String vendorsRecordString = getPage().waitForSelector(".q-card .justify-end .q-table__control:nth-child(3) .q-table__bottom-item").textContent();
        int vendorsRecord = Integer.parseInt(vendorsRecordString.substring(vendorsRecordString.indexOf("f") + 2));
        if (!(vendorsRecord == 1)) {
            Assert.fail("Searched Vendor Records are more then 1");
        }
        logger.info("1 record matched");
        commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("finalVendorAttachBtn")));
        getPage().waitForSelector("#attachVendorsDialogCloseBtn").click();
        String attachedVendorsRecord = getPage().waitForSelector(".q-card .justify-end .q-table__control:nth-child(3) .q-table__bottom-item").textContent();
        int vendorAttached = Integer.parseInt(attachedVendorsRecord.substring(attachedVendorsRecord.indexOf("f") + 2));
        if (!(vendorAttached == 1)) {
            Assert.fail("Attached Vendor records are not matched");
        }
    }

    public void documentUpload(String entiy) {
        String documentTab = "";
        String Name = "Test";
        String Description = "Test File Upload";
        String documentType = "Manual";
        String filePath = "C:\\Users\\qasadm\\Documents\\RMsmoke.docx";
        logger.info("Uploading Document");
        switch (entiy) {
            case "Part":
                documentTab = ".q-tab#partDetailsDocumentsTab";
                break;
            case "Asset":
                documentTab = ".q-tab#assetDetailsDocumentsTab";
                break;
            case "Work Order":
                documentTab = ".q-tab#workOrderDetailsDocumentsTab";
                break;
            case "Request":
                documentTab = ".q-tab#requestDetailsDocumentsTab";
                break;
            default:
                System.out.println("Unknown Entity");
        }
        commonPage.getPage().waitForSelector(documentTab).click();
        commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("documentAttachBtn")));
        commonPage.fillUsingLocator(getPage().locator(locators.locatorsPath.get("documentName")), Name);
        commonPage.fillUsingLocator(getPage().locator(locators.locatorsPath.get("documentDescription")), Description);
        try {
            commonPage.nssSelectDropDownUsingLocator(getPage().locator(locators.locatorsPath.get("documentType")), documentType);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
        SetInputFilesOptions filesOptions = new SetInputFilesOptions();
        filesOptions.setTimeout(60);
        commonPage.getPage().locator((locators.locatorsPath.get("documentFile"))).setInputFiles(Paths.get(filePath), filesOptions);
        getPage().waitForTimeout(1000);
        commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("saveAttachFile")));
        String attachedDocRecord = getPage().waitForSelector(".q-table__control:nth-child(3) .q-table__bottom-item").textContent();
        int attachedDoc = Integer.parseInt(attachedDocRecord.substring(attachedDocRecord.indexOf("f") + 2));
        if (!(attachedDoc == 1)) {
            Assert.fail("Document is not Attached");
        }
    }
}