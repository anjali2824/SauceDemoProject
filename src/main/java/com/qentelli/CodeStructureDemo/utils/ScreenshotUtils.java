package com.qentelli.CodeStructureDemo.utils;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.google.common.io.Files;

public class ScreenshotUtils {

    public static String captureScreenshot(WebDriver driver, String testName) {

        try {

            String folderPath = "reports/screenshots";

            File folder = new File(folderPath);

            if (!folder.exists()) {
                folder.mkdirs();
            }

            String timeStamp =
                    LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

            String fileName =
                    testName + "_" + timeStamp + ".png";

            String fullPath =
                    folderPath + "/" + fileName;

            File source =
                    ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File destination = new File(fullPath);

            Files.copy(source, destination);

            return "screenshots/" + fileName;
        }

        catch (Exception e) {
            throw new RuntimeException("Unable to take screenshot", e);
        }
    }
}