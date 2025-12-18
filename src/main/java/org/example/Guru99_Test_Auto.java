package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Random;

public class Guru99_Test_Auto {
    WebDriver driver;
    String loginPage;
    String userID;
    String password, homePage;
    String nameInput,nameOutPut, gender, dateOfBirthInput, dateOfBirthOutput, addressInput, addressOutput, city, state, pin, telephone, email;

    @BeforeTest
    public void beforeTest(){
        driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/V1/index.php");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        nameInput = "Tester";
        nameOutPut = "Tester";
        gender = "female";
        dateOfBirthInput = "08/08/1999";
        dateOfBirthOutput = "2025-09-08";
        addressInput = "345 PO\r\n" + "New York";
        addressOutput = "345 PO New York";
        city = "USA";
        state = "state";
        pin = "123456";
        telephone = "0987698897";
        email = "angela" + getRandomNumber() + "@gmail.com";

    }
    public int getRandomNumber(){
        Random rand = new Random();
        return rand.nextInt(99999);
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
    public void isDisplayElement(By by){
        WebElement element = driver.findElement(by);
        if(element.isDisplayed()){
//            return true;
        }
    }
    public void isText(By by, String values){
        WebElement element = driver.findElement(by);
//        Assert.assertEquals(by, "values");
    }

    @Test
    public void TC01_Register(){
        By hereClick = By.xpath("//a[text()='here']");
        By emailIdTextFill = By.name("emailid");
        By submitButton = By.name("btnLogin");
        loginPage = driver.getCurrentUrl();
        isClickElement(hereClick);
        isSendKey(emailIdTextFill, email);
        isClickElement(submitButton);

        userID = driver.findElement(By.xpath("//td[text()='User ID :']/following-sibling::td")).getText();
        System.out.println("USER: " + userID);

        password = driver.findElement(By.xpath("//td[text()='Password :']/following-sibling::td")).getText();
        System.out.println("PASSWORD: " + password);
    }
    @Test
    public void TC02_Login(){
        By userTextFill = By.name("uid");
        By userPasswordFill = By.name("password");
        By loginButton = By.name("btnLogin");

        driver.get(loginPage);
        isSendKey(userTextFill, userID);
        isSendKey(userPasswordFill, password);
        isClickElement(loginButton);
        homePage = driver.getCurrentUrl();
    }

    @Test
    public void TC03_New_Customer(){
//        driver.findElement(By.xpath("")).click();

        driver.get(homePage);
        By NewCustomerLinkText = By.xpath("//a[text()='New Customer']");
        By nameTextboxBy = By.name("name");
        By genderRadioBy = By.xpath("//input[@name='rad1' and @value='1'][2]");
        By addOfBirthTextboxBy = By.name("dob");
        By addressTextboxBy = By.name("addr");
        By cityTextboxBy = By.name("city");
        By stateTextboxBy = By.name("state");
        By pinTextboxBy = By.name("pinno");
        By phoneTextboxBy = By.name("telephoneno");
        By emailTextboxBy = By.name("emailid");
        By submitButton = By.name("sub");


        isClickElement(NewCustomerLinkText);
        isSendKey(nameTextboxBy, nameInput);
        isClickElement(genderRadioBy);
        isSendKey(addOfBirthTextboxBy, addressInput);
        isSendKey(addressTextboxBy, addressInput);
        isSendKey(cityTextboxBy, city);
        isSendKey(stateTextboxBy, state);
        isSendKey(pinTextboxBy, pin);
        isSendKey(phoneTextboxBy, telephone);
        isSendKey(emailTextboxBy, email);
        isClickElement(submitButton);
    }
    @Test
    public void TC04_New_Customer(){
//        driver.get(homePage);
    }
    @Test
    public void TC05_New_Customer(){
//        driver.get(homePage);

    }

    @AfterClass
    public void AfterTest(){
//        driver.quit();
    }
}
