package org.example;

import com.beust.jcommander.IVariableArity;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class StudyAutoTest {
    WebDriver driver;

    @BeforeTest
    public  void beforeClass(){
        driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/"); //*
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(30));
        driver.manage().window().maximize();
    }
    @Test
    public void TC_01(){
        //
        // đóng 1 tab đang active
        driver.close();
        // đóng trình duyệt
        driver.quit();  //*
        //Lấy ra ID hiện tại của tab/windown đang active
        String messengerID = driver.getWindowHandle();

        //Lấy ra tất cả các ID
        driver.getWindowHandles();

        //Switch tab/windown nào đó
        driver.switchTo().window(messengerID); //*

        //Tìm ra 1 element vs locatior nào đó
        WebElement emailTextbox = driver.findElement(By.cssSelector("")); //*

        //Tìm list web element
        List<WebElement> textbox = driver.findElements(By.cssSelector("")); //*


        //Trả về url của page hiện tại
        String homepageUrl = driver.getCurrentUrl(); //*

        //Trả về title của page hiện tại
        String Title = driver.getTitle();

        //Liên quan đến cookie (phieen làm viec) -> lưu cookie để dùng lại đăng nhập
        //Build frameword: share state of Class
        //Get cookie sau khi login sau -> giảm thời gian đăng nhập
        driver.manage().deleteAllCookies();

        //get ra log của browse
        driver.manage().logs().getAvailableLogTypes();

        // để tìm element
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); //*

        //
        driver.manage().window().maximize(); //*


        //Lấy ra vị trí hiện tại browser
        driver.manage().window().setPosition(new Point(0,0));

        //Lấy ra kích thước hiê tại của brouwser
        driver.manage().window().getSize();
        driver.manage().window().setSize(new Dimension(1920,1080));

        //Back to page
        driver.navigate().back();
        // Tải lại trang
        driver.navigate().forward();
        // tải la trang
        driver.navigate().refresh();

        //Windows/Tab
        //Alert
        //Frame/ifame
        driver.switchTo().alert(); //*

        driver.switchTo().window(""); //*

        driver.switchTo().frame(""); //*

        //WebBrowser command/method/AOI

        //driver instance/variable
        //WebElement command/method API [90% driver.findElement(By.id("");,
        driver.findElement(By.xpath("")).clear();
        driver.findElement(By.xpath("")).sendKeys(""); //find đi tìm

        WebElement element = driver.findElement(By.id("A")); // phải khai báo WebElement, vì findelement là tìm dữ liệu element
        //clear dữ liệu trước khi sendkey
        element.clear();

        //send key
        element.sendKeys("");

        //elemet.sendkeys(Keys.ENTER);
        element.isDisplayed();

        // click vào vutton/links/radio/checkbox
        element.click();

        //Verify textbox giá trị mong đợi
        element.getAttribute("");

        // Tên thuộc tính css: font/size/color/..
        element.getCssValue("");
        //  #4ab2f1

        //GUI
        element.getSize();
        element.getRect();

        //Tacke screeshot -> attach vào htlm report
        //Java Generic
        element.getScreenshotAs(OutputType.FILE);
        element.getScreenshotAs(OutputType.BASE64);
        element.getScreenshotAs(OutputType.BYTES);

        //Tên thẻ html
        //Dùng xpath
        // Đầu ra của thẻ bằng đầu vào của thẻ khác
        element = driver.findElement(By.cssSelector(""));

        //lấy tex
        element.getText();

        // is sẽ trả về đúng sai để verify dữ liệu, ng dùng nhìn thấy được và thao tác được
        element.isDisplayed();
        Assert.assertTrue(element.isDisplayed());

        // có thể thao thác được ko, ko phải là readondly field
        element.isEnabled();
        //radio, checkbox, dropdown
        element.isSelected();

        //
        element.submit();

    }

    @AfterClass
    public void After_Test(){
        driver.quit();
    }


    /*
--- BÀI Cài đặt
1. Tải jdk
2. Tải VS code/IJ
3. Tạo project gradle
4. Search Maven: https://mvnrepository.com/ có thể code POM/ Gadle
4.1 Tải TestNG:
4.2 Tải Selenium
4.3 Cài đặt webdriverManager
4.4 Cài đặt SLF4J hỗ trợ CDP với 2 loại API và Simple
--- BÀI  TestNG
TestNG là một testing franmework
Hỗ trợ quản lý tạo test suite/test case
Hỗ trợ test report

--- BÀI GIT
Pull/ Push Code/ Slack vs Github
console: Display log
Sources: view/create code
Netword: Check API
Aplication: Verify Local Storage
---
Với những trường hợp mà noti rất nhanh thì:
dùng tính năng debug: F12 -> Sources -> bên phải có nút debug -> di chuột bấm F8 -> qua elements bắt

--- Các java
Biến: gọi để gọi đi gọi lại dùng nhiều lần
Hàm - Biến - Class/Interface
[phạm_vi_truy_cập] [kiểu_trả_về] [tên_hàm]([tham_số]) {
    // phần thân hàm
    return giá_trị; // (nếu có)

Kểu dữ liệu trong Java
	+ Kiểu dữ liệu nguyên thủy (Primitive Type)
	-Number (float/double)            VD: float
	-Byte/Short/int/long/float/double VD: byte bnumber = 5
	-char
	-boolean
	+ Kiểu dữ liệu tham chiếu (Reference Type)
	-String     VD: String studenAddress = new String ("123 Hà Nội");
	-Array      VD: String[] studenNames = {"Nguyễn Văn Nam", "Ngô Sĩ Liên"};
	-Class      VD: WebDriver driver = new FirefoxDriver();
	-Interface  VD: JavascriptExecutor jsExxcutor = (javascriptExecutor) driver;
	-Collection VD: WebElement emailTextbox = driver.findElement(By.id(""));
	            VD: List <WebElemnt> button = driver.findElement(BY.id("");  // có thể lưu trùng
				   Set<String> alllWwindows = driver.getWindowHandles();   // không lưu trùng
	Void không cần trả về -> Hàm tương tác với trình duyệt: close, back, click, swich
}					      -> hàm lấy Dữ liệu: lấy id, lấy giá trị
--
1. Nếu như các hàm bắt đầu là get thì trả về dữ liệu:
	- Browser
	+ driver.getTitle()
	+ driver.getCurrentUrl()
	- Element
	+ driver.getText()
	+ driver.getCSSValue()

   Ngoại lệ: driver.get("url") => trả về kiểu void
   -- Luôn luôn đi kèm với hàm Assert.assểtquels
   -- Nên tạo biến để store khi dùng lại nhiều steps
   String homePageTitle = driver.getTitle();
   -- Nếu dùng 1 lần thì ko cần
   Assert.assertEquals(driver.getCurrentUrl(), "url");
2. Nếu như các hàm bắt đầu là is trả về dữ liệu boolean (true/false)
   + isEnabled()
   + isDissplayed()
   + isSelected()
   + isMultiple()
   -- Luôn luôn đi kèm với hàm Assert.assertTrue/Assert.assertFalse
3. Các hàm còn lại ko cần trả về kiểu dữ liệu
   + back
   + forward
   + click
   + clear
   + select
4. Có thể khai báo trức tiếp hoặc khai báo biến để dùng cho nhiều steps
   + 1 step: driver.findElement(By.name("")).click();
             driver.findElement(By.name("")).sendKeys("");
	+ nhiều steps (khai báo biến)
			 WebElement emailTextbox = driver.findElement(By.name(""));
			 emailTextbox.clear();
			 emailTextbox.sendKeys("");
5. Không khai báo element khi chưa khởi tạo browser và open URL



--Các tip
1. Dùng dev tool, Ctrl + F. trỏ vào thẻ copy chọn xpath + thêm thẻ ở đầu -> tìm cho nó là duy nhất
2. Tab console: Verify dữ liệu
	document.querylector("CSS").click(); có thể có nhiều tao tác
	document.querylector("CSS").value
	$x("count(xpath)")->  Đếm số node
	$$("count(CSS)") -> Đếm số node
3. nếu thẻ bị ẩn/ alrt thì dùng tính năng debug của dev tool
1. nếu error message có thể tận dụng được
     */
}
