package PageFactory;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import io.cucumber.java.Scenario;
import listners.CustomAbstractTestNGCucumberTests;

import java.io.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class CommonExcelValidation {
    private static CSVWriter writer;
    public static boolean csvCreated = false;

    // Checks the CSV File exist
    public static boolean containsCSVFile(String folderPath) {
        File folder = new File(folderPath);
        // Check if the specified path is a directory
        if (!folder.isDirectory()) {
            System.out.println("Invalid directory path.");
            return false;
        }
        // Get all files in the directory
        File[] files = folder.listFiles();
        // Check if files exist and look for CSV files
        if (files != null) {
            for (File file : files) {
                if (file.isFile() && file.getName().toLowerCase().endsWith(".csv")) {
                    System.out.println("CSV file found: " + file.getName());
                    return true; // Found a CSV file
                }
            }
        }
        System.out.println("No CSV file found in the directory.");
        return false; // No CSV file found
    }

    // Creating CSV with Headings
    public static void createCSV(String csvFolderPath) {
        if (!containsCSVFile(csvFolderPath)) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(constant.dateTimeFormat);
            LocalDateTime currentDateTime = LocalDateTime.now();
            String formattedDateTime = currentDateTime.format(formatter);
            String fileName = "/" + constant.ProductName + "-" + formattedDateTime + constant.excelReportExtenion;
            String filePath = csvFolderPath + fileName;
            PWFactory.csvPath.set(filePath);
            CustomAbstractTestNGCucumberTests.csvFileName = fileName;
            CustomAbstractTestNGCucumberTests.csvPath = filePath;
            try {
                writer = new CSVWriter(new FileWriter(filePath));
                String[] header = {
                        "Product", "TC_ID", "TC_Category", "TC_Title", "TC_Layer", "TC_Customers", "TC_FixVersion",
                        "DateTime_Started", "DateTime_Finished", "TestRun-Duration", "TestRun-Result",
                        "TestRun-Retries", "Env-CoreServiceVersion", "Env-EnvName", "Env-StackName"
                };
                writer.writeNext(header);
                // Set the flag indicating CSV creation is complete
                csvCreated = true;
                writer.close();
                System.out.println("CSV file created successfully");
            } catch (IOException e) {
                System.err.println("Error creating CSV file: " + e.getMessage());
            }
        } else {
            System.out.println("CSV file already created, skipping creation.");
        }
    }

    //Collecting Results data in after method
    public static void endTime(Scenario scenario) {
        LocalDateTime currentDateTime = LocalDateTime.now();
        String formattedDateTime = currentDateTime.format(PWFactory.formatter);
        PWFactory.timeTCEnd.set(formattedDateTime);
        LocalDateTime startDateTime = LocalDateTime.parse(PWFactory.timeTCStart.get(), PWFactory.formatter);
        LocalDateTime endDateTime = LocalDateTime.parse(PWFactory.timeTCEnd.get(), PWFactory.formatter);
        Duration duration = Duration.between(startDateTime, endDateTime);
        String formattedDuration = formatDuration(duration);
        PWFactory.durationTC.set(formattedDuration);
    }

    public static String formatDuration(Duration duration) {
        long seconds = duration.getSeconds();
        long hours = seconds / 3600;
        long minutes = (seconds % 3600) / 60;
        seconds %= 60;
        return String.format("%d:%02d:%02d", hours, minutes, seconds);
    }

    public static void addResultsInCSVFile(String tcId, String status) {
        String fileName = PWFactory.csvPath.get();
        try {
            CSVReader reader = new CSVReader(new FileReader(fileName));
            List<String[]> rows = reader.readAll();
            boolean found = false;
            for (String[] row : rows) {
                if (row.length > 1 && row[1].equals(tcId)) {
                    row[0] = constant.ProductName;
                    row[1] = tcId;
                    row[2] = PWFactory.tcCategory.get();
                    row[3] = PWFactory.tcTitle.get();
                    row[4] = "UI";
                    row[5] = PWFactory.tcCustomer.get();
                    row[6] = PWFactory.tcFixVersion.get();
                    row[7] = PWFactory.timeTCStart.get();
                    row[8] = PWFactory.timeTCEnd.get();
                    row[9] = PWFactory.durationTC.get();
                    row[10] = status;
                    row[11] = Integer.toString(PWFactory.retries.get() - 1);
                    row[12] = PWFactory.CoreServiceVersion.get();
                    row[13] = PWFactory.secreteProperties.getProperty("envName");
                    row[14] = PWFactory.stackName.get();
                    ;
                    found = true;
                    break;
                }
            }
            if (found) {
                writer = new CSVWriter(new FileWriter(fileName));
                writer.writeAll(rows);
            }
            if (!found) {
                writer = new CSVWriter(new FileWriter(fileName, true));
                String[] newRow = {constant.ProductName, tcId, PWFactory.tcCategory.get(), PWFactory.tcTitle.get(), "UI", PWFactory.tcCustomer.get(), PWFactory.tcFixVersion.get(),
                        PWFactory.timeTCStart.get(), PWFactory.timeTCEnd.get(), PWFactory.durationTC.get(), status, Integer.toString(PWFactory.retries.get() - 1),
                        PWFactory.CoreServiceVersion.get(), PWFactory.secreteProperties.getProperty("envName"), PWFactory.stackName.get()};
                writer.writeNext(newRow);
            }
            writer.close();
            System.out.println("Row added/updated successfully in CSV");
        } catch (Exception e) {
            System.err.println("Error adding/updating row in CSV file: " + e.getMessage());
        }
    }

    //getting CSV file path form the Automation Results folder
    public static String getCSVFilePath(String folderPath) {
        File folder = new File(folderPath);
        List<String> csvFilePathList = new ArrayList<>();
        if (folder.exists() && folder.isDirectory()) {
            File[] csvFiles = folder.listFiles(new FilenameFilter() {
                @Override
                public boolean accept(File dir, String name) {
                    return name.toLowerCase().endsWith(".csv");
                }
            });
            if (csvFiles != null) {
                for (File csvFile : csvFiles) {
                    return csvFile.getAbsolutePath();
                }
            }
        }
        return "";
    }

    public static String lastModifiedFile(String path) {
        // Create a File object representing the folder
        File folder = new File(path);
        // List all directories in the folder
        File[] directories = folder.listFiles(File::isDirectory);
        if (directories != null && directories.length > 0) {
            File[] reportDirectories = Arrays.stream(directories)
                    .filter(dir -> dir.getName().startsWith("Report"))
                    .toArray(File[]::new);
            if (reportDirectories.length > 0) {
                // Sort directories by last modified time in descending order
                Arrays.sort(reportDirectories, Comparator.comparingLong(File::lastModified).reversed());
                // Get the last created directory
                File lastCreatedDirectory = reportDirectories[0];
                // Print the path of the last created directory
                System.out.println("Last created directory: " + lastCreatedDirectory.getAbsolutePath());
                return lastCreatedDirectory.getAbsolutePath();
            } else {
                System.out.println("No directories starting with 'Report' found in the specified folder.");
                return null;
            }
        } else {
            System.out.println("No directories found in the specified folder.");
            return null;
        }
    }
}