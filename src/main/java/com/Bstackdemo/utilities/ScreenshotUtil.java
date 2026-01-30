package com.Bstackdemo.utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    private static final String timestampFolder;

    // Static block to initialize only once per test suite run
    static {
        timestampFolder = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
    }

    public static String captureScreenshot(WebDriver driver, String stepName) {
        String baseDir = System.getProperty("user.dir") + "/screenshots/" + timestampFolder;
        String filePath = baseDir + "/" + stepName + ".png";

        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File(filePath);
        try {
            Files.createDirectories(Paths.get(baseDir));
            Files.copy(srcFile.toPath(), destFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return filePath;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
