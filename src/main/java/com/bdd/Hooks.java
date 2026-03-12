package com.bdd;

import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.io.File;
import java.nio.file.Files;

public class Hooks {

    private WebDriver driver;

    public Hooks(WebDriver driver) {
        this.driver = driver;
    }

    @AfterStep
    public void takeScreenshotAfterStep(Scenario scenario) {
        byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        scenario.attach(screenshot, "image/png", "step-screenshot");
    }
}
