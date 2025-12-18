package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class Topic_07_Textbox_TextArea {

    WebDriver driver;
    String userID;
    String password, homePage;
    String nameInput,nameOutPut, gender, dateOfBirth, address, city, state, pin, telephone, email;
    String URLs = "https://demo.guru99.com/V1/index.php";

    @BeforeTest
    public void before_test(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(100));
        driver.get(URLs);
    }

    @Test
    public void test(){
        By NewCustomerLinkText = By.xpath("//a[text()='Edit Customer']");
        By nameTextboxBy = By.name("name");
        By genderRadioBy = By.xpath("//input[@value='1']");
        By addOfBirthTextboxBy = By.name("");
        By addressTextboxBy = By.name("addr");
        By cityTextboxBy = By.name("city");
        By stateTextboxBy = By.name("state");
        By pinTextboxBy = By.name("pinno");
        By phoneTextboxBy = By.name("telephoneno");
        By emailTextboxBy = By.name("emailid");

        isClickElement(NewCustomerLinkText);
        isSendKey(nameTextboxBy, nameInput);

    }

    @AfterTest
    public void after_test(){
        driver.quit();

    }

    public void isClickElement (By by){
        WebElement element = driver.findElement(by);
        element.click();
    }

    public void isSendKey (By by, String values){
        WebElement element = driver.findElement(by);
        element.clear();
        element.sendKeys(values);
    }
    public void isText(By by, String values){
        WebElement element = driver.findElement(by);
        Assert.assertEquals(by, "values");
    }
}
