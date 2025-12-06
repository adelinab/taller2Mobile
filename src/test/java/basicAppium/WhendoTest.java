package basicAppium;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class WhendoTest {

    private AppiumDriver device;

    @BeforeEach
    public void setup() throws MalformedURLException {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("appium:deviceName","2025JBGROUP");
        capabilities.setCapability("appium:platformVersion","9.0");
        capabilities.setCapability("appium:appPackage","com.vrproductiveapps.whendo");
        capabilities.setCapability("appium:appActivity","com.vrproductiveapps.whendo.ui.HomeActivity");
        capabilities.setCapability("platformName","Android");
        capabilities.setCapability("appium:automationName","uiautomator2");

        device = new AndroidDriver( new URL("http://127.0.0.1:4723/"),capabilities);
        device.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
    }
    
    @Test
    public void verifyCreateTask() throws InterruptedException {

        String titulo ="AUTO"+System.currentTimeMillis();
        String note = "this is a note";
        //click +
        device.findElement(By.id("com.vrproductiveapps.whendo:id/fab")).click();
        // type title
        device.findElement(By.id("com.vrproductiveapps.whendo:id/noteTextTitle")).sendKeys(titulo);
        // type notes
        device.findElement(By.id("com.vrproductiveapps.whendo:id/noteTextNotes")).sendKeys(note);

        // click save
        device.findElement(By.id("com.vrproductiveapps.whendo:id/saveItem")).click();
        //verify name task

        Assertions.assertTrue(device.findElements(By.xpath("//android.widget.TextView[@text='"+titulo+"' and not(contains(@resource-id,'text2'))]")).size() == 1,
                "The task was not created successfully");


    }

    @Test
    public void verifyEditTask() throws InterruptedException {

        String primertitulo ="AUTO"+System.currentTimeMillis();
        String primeranote = "this is a note";

        String segundotitulo ="UPDATE "+System.currentTimeMillis();
        String segundonote = "Update note";
        //click +
        device.findElement(By.id("com.vrproductiveapps.whendo:id/fab")).click();
        // type title
        device.findElement(By.id("com.vrproductiveapps.whendo:id/noteTextTitle")).sendKeys(primertitulo);
        // type notes
        device.findElement(By.id("com.vrproductiveapps.whendo:id/noteTextNotes")).sendKeys(primeranote);

        // click save
        device.findElement(By.id("com.vrproductiveapps.whendo:id/saveItem")).click();
        //verify name task

        device.findElement(By.xpath(
                "//android.widget.TextView[@resource-id=\"com.vrproductiveapps.whendo:id/home_list_item_text\" and @text=\""
                        + primertitulo + "\"]"
        )).click();

        device.findElement(By.id("com.vrproductiveapps.whendo:id/noteTextTitle")).clear();
        device.findElement(By.id("com.vrproductiveapps.whendo:id/noteTextTitle")).sendKeys(segundotitulo);

        device.findElement(By.id("com.vrproductiveapps.whendo:id/noteTextNotes")).clear();
        device.findElement(By.id("com.vrproductiveapps.whendo:id/noteTextNotes")).sendKeys(segundonote);

        device.findElement(By.id("com.vrproductiveapps.whendo:id/note_item_urgent")).click();

        device.findElement(By.id("com.vrproductiveapps.whendo:id/saveItem")).click();

        Assertions.assertTrue(
                device.findElements(By.xpath("//android.widget.TextView[@resource-id=\"com.vrproductiveapps.whendo:id/home_list_item_text\" and @text=\""
                        + segundotitulo + "\"]")).size() == 1,
                "The task was not edited successfully"
        );



        Assertions.assertTrue(
                device.findElements(By.xpath("//android.widget.TextView[@resource-id=\"com.vrproductiveapps.whendo:id/home_list_item_text2\" and @text=\""
                        + segundonote + "\"]")).size() == 1,
                "Note was not updated"
        );
    }

    @Test
    public void verifyDeleteTask() throws InterruptedException {

        String titulo ="AUTO"+System.currentTimeMillis();
        String note = "this is a note";
        //click +
        device.findElement(By.id("com.vrproductiveapps.whendo:id/fab")).click();
        // type title
        device.findElement(By.id("com.vrproductiveapps.whendo:id/noteTextTitle")).sendKeys(titulo);
        // type notes
        device.findElement(By.id("com.vrproductiveapps.whendo:id/noteTextNotes")).sendKeys(note);

        // click save
        device.findElement(By.id("com.vrproductiveapps.whendo:id/saveItem")).click();
        //verify name task

        device.findElement(By.xpath(
                "//android.widget.TextView[@resource-id=\"com.vrproductiveapps.whendo:id/home_list_item_text\" and @text=\""
                        + titulo + "\"]"
        )).click();

        device.findElement(By.id("com.vrproductiveapps.whendo:id/deleteItem")).click();
        device.findElement(By.id("android:id/button1")).click();

        Assertions.assertTrue(
                device.findElements(By.xpath("//android.widget.TextView[@resource-id=\"com.vrproductiveapps.whendo:id/home_list_item_text\" and @text=\""
                        + titulo + "\"]")).size() == 0,
                "The task was not deleted"
        );
    }

    @AfterEach
    public void close(){
        device.quit();
    }

}