package pageObjectModels;

import PageFactory.PWFactory;
import PageFactory.constant;
import com.microsoft.playwright.Locator;
import io.cucumber.datatable.DataTable;
import locators.LocatorsMap;
import org.testng.Assert;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;

public class VendorPageObject extends PWFactory {

    public CommonPageObject commonPage = new CommonPageObject();
    public LocatorsMap locators = new LocatorsMap();

    public void createVendorBtn() {
        logger.info("User is creating the Vendor by clicking on Create Button");
        try {
            commonPage.clickFunction("createVendor");
            commonPage.waitForVisibility(".q-dialog .q-card");
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void createVendor(String name, DataTable dt) {
        logger.info("user is going to fill the Create Vendor form");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        commonPage.fillUsingLocator(getPage().locator(locators.locatorsPath.get("Name")), name + " - " + constant.getTodaysDate());
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void vendorDetail(DataTable dt) {
        logger.info("Going to fill the other filed values of Vendor");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void createVendorContact() {
        logger.info("User is clicking on Create contact Button on Vendor Page");
        try {
            commonPage.clickFunction("contactCreateBtn");
            commonPage.waitForVisibility(".q-dialog .q-card");
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void vendorContactDetail(DataTable dt) {
        logger.info("Going to fill the other filed values of Vendor Contact");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void createVendorContactBtn() {
        logger.info("User is creating the Contact by clicking on Create Button on Create Contacts PopUp");
        try {
            commonPage.clickFunction("createContactPopupBtn");
            commonPage.waitForVisibility(".q-expansion-item__content .q-table tbody .q-tr");
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    public void uploadDocumentOnVendor(DataTable dt)
    {
        commonPage.getPage().waitForSelector("#vendorDetailsDocumentsTab").click();
        commonPage.getPage().waitForSelector("#attachDocumentsBtn").click();
        logger.info("Going to fill the Vendor Document Popup");
        List<Map<String, String>> inputTable = dt.asMaps(String.class, String.class);
        if (inputTable.size() > 0) {
            try {
                commonPage.writeDataToFields(inputTable.get(0));
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
        Path filePath = Paths.get(System.getProperty("user.home"), "Documents", "RMsmoke.docx");;
        Locator.SetInputFilesOptions filesOptions = new Locator.SetInputFilesOptions();
        filesOptions.setTimeout(60);
        Locator fileInputLocator = commonPage.getPage().locator(locators.locatorsPath.get("documentFile"));
        fileInputLocator.setInputFiles(filePath, filesOptions);
        getPage().waitForTimeout(1000);
        commonPage.clickUsingLocator(getPage().locator(locators.locatorsPath.get("saveAttachFile")));
        String attachedDocRecord = getPage().waitForSelector(".q-table__control:nth-child(3) .q-table__bottom-item").textContent();
        int attachedDoc = Integer.parseInt(attachedDocRecord.substring(attachedDocRecord.indexOf("f") + 2));
        if(!(attachedDoc ==1)) {
            Assert.fail("Document is not Attached");
        }
    }
}