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

public class Browser_Element_Login_Command_Test {
    // Trước khi làm phải manual test case đẻ năm được hành vi của 1 testcase
    WebDriver driver;
    By emailTextBoxBy = By.id("mail");
    By ageOver18ButtonBy = By.id("over_18");
    By eduTextBoxBy = By.id("edu");
    By user5TextBy = By.xpath("//h5[text()='Name: User5']");

    By passwordFileBy = By.id("disable_password");
    By biographyFileBy = By.id("bio");
    By developmentCheckbox = By.id("development");
    By javaCheckbox = By.id("java");

    @BeforeTest
    public void beforeTest() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    @Test
    public void BROWSER_TC_01_Verify_Url() {
        driver.get("https://live.techpanda.org/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        driver.findElement(By.xpath("//div[@class='footer']//a[@title='My Account'][normalize-space()='My Account']")).click();
        String loginUrl = driver.getCurrentUrl();
        Assert.assertEquals(loginUrl, "https://live.techpanda.org/index.php/customer/account/login/");

        driver.findElement(By.xpath("//a[@title='Create an Account'][@class='button']")).click();
        String registerUrl = driver.getCurrentUrl();
        Assert.assertEquals(registerUrl, "https://live.techpanda.org/index.php/customer/account/create/");
    }

    @Test
    public void BROWSER_TC_02_Verify_Title() {
        driver.get("http://live.techpanda.org/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        driver.findElement(By.xpath("//div[@class='footer']//a[@title='My Account'][normalize-space()='My Account']")).click();
        String loginTitle = driver.getTitle();
        Assert.assertEquals(loginTitle, "Customer Login");

        driver.findElement(By.xpath("//a[@title='Create an Account'][@class='button']")).click();
        String registerTitle = driver.getTitle();
        Assert.assertEquals(registerTitle, "Create New Customer Account");
    }

    @Test
    public void BROWSER_TC_03_Navigate_function() {
        driver.get("https://live.techpanda.org/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        driver.findElement(By.xpath("//div[@class='footer']//a[@title='My Account'][normalize-space()='My Account']")).click();
        driver.findElement(By.xpath("//a[@title='Create an Account'][@class='button']")).click();
        String LoginUrl = driver.getCurrentUrl();
        Assert.assertEquals(LoginUrl, "https://live.techpanda.org/index.php/customer/account/create/");

        driver.navigate().back();
        String registerUrl = driver.getCurrentUrl();
        Assert.assertEquals(registerUrl, "https://live.techpanda.org/index.php/customer/account/login/");
        driver.navigate().forward();
        String registerTitle = driver.getTitle();
        Assert.assertEquals(registerTitle, "Create New Customer Account");
    }

    @Test
    public void BROWSER_TC_04_Get_Page_Source_Code() {
        driver.get("http://live.techpanda.org/");
        driver.findElement(By.xpath("//div[@class='footer']//a[@title='My Account'][normalize-space()='My Account']")).click();
        String loginPage = driver.getPageSource();
        Assert.assertTrue(loginPage.contains("Login or Create an Account"));

        driver.findElement(By.xpath("//a[@title='Create an Account'][@class='button']")).click();
        String createPage = driver.getPageSource();
        Assert.assertTrue(createPage.contains("Create an Account"));
    }

    @Test
    public void ELEMENT_TC_01_Kiem_Tra_Phan_Tu_Displayed(){
        driver.get("https://automationfc.github.io/basic-form/index.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        WebElement emailText = driver.findElement(By.id("mail"));
        if (emailText.isDisplayed()) {
            emailText.sendKeys("Automation testing");
            System.out.println("Emailtext box is display");
        }else{
            System.out.println("Emailtext box not display");
            }

        WebElement ageButton = driver.findElement(By.id("over_18"));
        if (ageButton.isDisplayed()) {
            ageButton.click();
            System.out.println("AgeButton is display");
        }else {
            System.out.println("AgeButton is not display");

        }

        WebElement eduText = driver.findElement(By.id("edu"));
        if (eduText.isDisplayed()) {
            eduText.sendKeys("EduText testing");
            System.out.println("EduText box is display");
        }else{
            System.out.println("EduText box not display");
        }

        WebElement nameTex = driver.findElement(By.xpath("//img[@alt='User Avatar 05']"));
        if (nameTex.isDisplayed()){
            System.out.println("Name Tex is not display");
        }else {
            System.out.println("Name Tex is display");
        }
    }

//Refaactor
    @Test
    public void ELEMENT_TC_02_Is_Displayed_Refactor(){

        if(isElementDisplayed(emailTextBoxBy)){
            sendkeyToElement(emailTextBoxBy, "Automation testing");
        }
        if (isElementDisplayed(ageOver18ButtonBy)){
            clickToElement(ageOver18ButtonBy);
        }
        if (isElementDisplayed(eduTextBoxBy)){
            sendkeyToElement(emailTextBoxBy, "Automation tesint");
        }
        Assert.assertFalse(isElementDisplayed(user5TextBy));

    }
    // Ham refactor code displayed
    public boolean isElementDisplayed(By by){
        WebElement element = driver.findElement(by);
        if (element.isDisplayed()){
            System.out.println("Element [" + by + "] is display");
            return true;
        }else {
            System.out.println("Element [" + by + "] is not display]");
            return false;
        }
    }

    // Ham refactor sendkey
    public void sendkeyToElement(By by, String value){
        WebElement element = driver.findElement(by);
        element.clear();
        element.sendKeys(value);
        element.click();
    }

    // Ham refactor click
    public void clickToElement(By by){
        WebElement element = driver.findElement(by);
        element.click();
    }

    // Ham refactor enable
    public boolean isElementEnable(By by){
        WebElement element = driver.findElement(by);
        if (element.isEnabled()){
            System.out.println("Element [" + by + "] is enable");
            return true;
        }else {
            System.out.println("Element [" + by + "] is disable");
            return false;
        }
    }

    //Refactor selected
    public boolean isElementSelected(By by){
        WebElement element = driver.findElement(by);
        if(element.isSelected()){
            System.out.println("Element [" + by + "] is selected");
            return true;
        }else {
            System.out.println("Element [" + by + "] is diselected");
            return false;
        }
    }

    //Het

    @Test
    public void ELEMENT_TC_03_Kiem_Tra_Phan_Tu_Selected(){
        driver.get("https://automationfc.github.io/basic-form/index.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        Assert.assertTrue(isElementEnable(emailTextBoxBy));
        Assert.assertTrue(isElementEnable(ageOver18ButtonBy));
        Assert.assertTrue(isElementEnable(eduTextBoxBy));
        Assert.assertTrue(isElementEnable(user5TextBy));

        Assert.assertFalse(isElementEnable(passwordFileBy));
        Assert.assertFalse(isElementEnable(biographyFileBy));

    }

    @Test
    public void ELEMENT_TC_04_Register_Function_At_MailChimp(){
        driver.get("https://automationfc.github.io/basic-form/index.html");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        clickToElement(ageOver18ButtonBy);
        clickToElement(developmentCheckbox);

        Assert.assertTrue(isElementSelected(ageOver18ButtonBy));
        Assert.assertTrue(isElementSelected(developmentCheckbox));
        Assert.assertFalse(isElementSelected(javaCheckbox));

        clickToElement(ageOver18ButtonBy);
        clickToElement(developmentCheckbox);

        Assert.assertTrue(isElementSelected(ageOver18ButtonBy));
        Assert.assertFalse(isElementSelected(developmentCheckbox));
        Assert.assertFalse(isElementSelected(javaCheckbox));
    }

    @Test
    public void LOGIN_TC_01_Login_With_empty_Email_and_Password(){

    }

    @Test
    public void LOGIN_TC_02_Login_With_invalid_Email(){

    }

    @Test
    public void LOGIN_TC_03_with_Password_5_characters(){

    }

    @Test
    public void LOGIN_TC_04_Login_With_incorrect_Email_Password(){

    }

    @AfterClass
    public void After_Class() {
        driver.quit();
    }

}
