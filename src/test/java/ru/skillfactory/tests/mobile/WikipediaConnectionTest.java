package ru.skillfactory.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.net.URL;

public class WikipediaConnectionTest {

    @Test
    public void shouldConnectToAndroidEmulator() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options().setDeviceName("Pixel 8").setUdid(
                "emulator-5554").setPlatformVersion("15").setAppPackage("org.wikipedia").setNoReset(true);

        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

        try {
            String platform = String.valueOf(driver.getCapabilities().getCapability("platformName"));

            System.out.println("Platform: " + platform);
            System.out.println("Session ID: " + driver.getSessionId());

            Assert.assertEquals(platform, "ANDROID", "Не удалось подключиться к Android");

        } finally {
            driver.quit();
        }
    }
}