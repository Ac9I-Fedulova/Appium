import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.MalformedURLException;
import java.net.URL;

public class AppiumTest {

    private AppiumDriver driver;
    private MobileObjects mobileObjects;

    private String textToSet = "Netology";
    private String startText = "Hello UiAutomator!";

    private URL getUrl() {
        try {
            return new URL("http://127.0.0.1:4723");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @BeforeEach
    public void setUp() {
        DesiredCapabilities desiredCapabilities = new DesiredCapabilities();
        desiredCapabilities.setCapability("platformName", "Android");
        desiredCapabilities.setCapability("appium:deviceName", "Some name");
        desiredCapabilities.setCapability("appium:appPackage", "ru.netology.testing.uiautomator");
        desiredCapabilities.setCapability("appium:appActivity", "ru.netology.testing.uiautomator.MainActivity");
        desiredCapabilities.setCapability("appium:automationName", "UiAutomator2");
        desiredCapabilities.setCapability("appium:ensureWebviewsHavePages", true);
        desiredCapabilities.setCapability("appium:nativeWebScreenshot", true);
        desiredCapabilities.setCapability("appium:newCommandTimeout", 3600);
        desiredCapabilities.setCapability("appium:connectHardwareKeyboard", true);

        driver = new AndroidDriver(getUrl(), desiredCapabilities);
        mobileObjects = new MobileObjects(driver);
    }
/// проверить как в андройд студио
    @Test
    public void emptyInputFieldTest() {
        mobileObjects.inputField.isDisplayed();
        mobileObjects.inputField.click();
        mobileObjects.inputField.sendKeys("   ");
        driver.hideKeyboard();
        mobileObjects.btnChange.isDisplayed();
        mobileObjects.btnChange.click();
        mobileObjects.textToBeChanged.isDisplayed();
        Assertions.assertEquals(startText, mobileObjects.textToBeChanged.getText());
        mobileObjects.inputField.click();
        mobileObjects.inputField.clear();
        driver.hideKeyboard();
        mobileObjects.btnChange.isDisplayed();
        mobileObjects.btnChange.click();
        Assertions.assertEquals(startText, mobileObjects.textToBeChanged.getText());
    }

    @Test
    public void openTextInAnotherActivityTest() {
        mobileObjects.inputField.isDisplayed();
        mobileObjects.inputField.click();
        mobileObjects.inputField.sendKeys(textToSet);
        driver.hideKeyboard();
        mobileObjects.btnActivity.isDisplayed();
        mobileObjects.btnActivity.click();
        mobileObjects.textOnNewPage.isDisplayed();
        Assertions.assertEquals(textToSet, mobileObjects.textOnNewPage.getText());
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
