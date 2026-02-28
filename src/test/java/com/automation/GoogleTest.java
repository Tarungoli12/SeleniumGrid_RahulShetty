package com.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;
import java.net.MalformedURLException;
import java.net.URL;

public class GoogleTest {

    @Test
    public void LoginTest() throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability(CapabilityType.BROWSER_NAME,"chrome");
        WebDriver driver = new RemoteWebDriver(new URL("http://10.36.128.215:4444"),capabilities);
        driver.get("https://google.com");
        WebElement input = driver.findElement(By.name("q"));
        input.sendKeys("Hello");
        input.sendKeys(Keys.ENTER);
        System.out.println(driver.getTitle());
        driver.close();
    }
}
