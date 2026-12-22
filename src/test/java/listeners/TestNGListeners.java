package listeners;

import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import tests.TestBase;
import utilities.ScreenShotManager;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class TestNGListeners implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("START: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("TestCase Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("TestCase Failed: " + result.getName());
        if (TestBase.getDriver() == null) {
            return;
        }
        try {
            String path = ScreenShotManager.takeScreenShot(TestBase.getDriver(), screenshotName(result));
            try (InputStream image = new FileInputStream(path)) {
                Allure.attachment("Failure ScreenShot", "image/png", image,
                        AttachmentOptions.withFileExtension(".png"));
            }
        } catch (IOException e) {
            System.out.println("Couldn't attach the screenshot: " + e.getMessage());
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Suite Finished: " + context.getName());
    }

    /** Test name, plus the first data value for data-driven tests so each case keeps its own file. */
    private String screenshotName(ITestResult result) {
        Object[] parameters = result.getParameters();
        if (parameters.length == 0) {
            return result.getName();
        }
        String firstValue = String.valueOf(parameters[0]).replaceAll("[^A-Za-z0-9]+", "_");
        return result.getName() + "-" + firstValue;
    }
}
