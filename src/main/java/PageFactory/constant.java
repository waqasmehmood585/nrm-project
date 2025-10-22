package PageFactory;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class constant extends PWFactory {

    public final static int maxReTryCount = Integer.parseInt(properties.getProperty("Retry_Count").trim());
    public final static String dateTimeFormat = "yyyy-MM-dd-HH-mm-ss";
    public final static String ProductName = "repair-maintenance";
    public final static String excelReportExtenion = ".csv";
    public final static String urlPart1 = "https://";
    public final static String urlPart2 = ".nakisancp.com/";
    public final static String Cockpit = urlPart1 + secreteProperties.getProperty("CustomerName") + urlPart2 + "cockpit/";
    public final static String ProductCenter = urlPart1 + secreteProperties.getProperty("CustomerName") + urlPart2 + secreteProperties.getProperty("envName") + "/" + ProductName + "/";

    public final static String excelReportPath = "";

    public final static String NRM = urlPart1 + secreteProperties.getProperty("CustomerName") + urlPart2 + secreteProperties.getProperty("envName") + "/" + ProductName + "/";
    public final static String nrmLocal = "http://" + secreteProperties.getProperty("envName") + "/dev/repair-maintenance/auth/login";
    public final static boolean runOnNCP = Boolean.parseBoolean(secreteProperties.getProperty("runOnNCP"));

    public static String getTodaysDate() {
        String outputDateTime;
        Date todayDate = new Date();
        DateFormat dateFormatter = new SimpleDateFormat("dd-MMM");
        outputDateTime = dateFormatter.format(todayDate);
        return outputDateTime;
    }
}