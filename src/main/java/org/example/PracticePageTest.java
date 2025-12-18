package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Set;

public class PracticePageTest {
    @Test
    public void Radio_Button_Example(){
        //Khoi tạo Webdriver
        WebDriver driver;
        //Khoi tao voi ChromeDriver
        driver = new ChromeDriver();
        //Khoi tao max screen
        driver.manage().window().maximize();
        //Khoi tao time cho
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //Open trang home
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));

        //Click radio 1
        driver.findElement(By.cssSelector("input.radioButton[value=radio1]")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10));

        //Click radio 2
        driver.findElement(By.cssSelector("input.radioButton[value=radio2]")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10));

        //Click radio3
        driver.findElement(By.cssSelector("input.radioButton[value=radio3]")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));

        //Tắt browser
        driver.quit();
        System.out.println("Done: Radio Button Example");
    }
    @Test
    public void Suggession_Class_Example() throws InterruptedException {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));
        //Select 1 suggession
        driver.findElement(By.cssSelector("input#autocomplete")).sendKeys("viet");
        //Click bàn phim
        Actions act = new Actions(driver);
        act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).perform();
        driver.findElement(By.cssSelector("input#autocomplete")).click();
        Thread.sleep(2000);
        System.out.println("Done: Suggestion Class Example");
        driver.quit();
        //Select 2 suggession
    }
    @Test
    public void Dropdown_Example() throws InterruptedException {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.findElement(By.cssSelector("button#openwindow")).click();
        Thread.sleep(100);

        //Click option 1
        driver.findElement(By.cssSelector("#dropdown-class-example")).click();
        driver.findElement(By.cssSelector("option[value=option1]")).click();
        driver.findElement(By.cssSelector("#dropdown-class-example")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));
        //Click option 2
        driver.findElement(By.cssSelector("#dropdown-class-example")).click();
        driver.findElement(By.cssSelector("option[value=option2]")).click();
        driver.findElement(By.cssSelector("#dropdown-class-example")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));
        //Click option 3
        driver.findElement(By.cssSelector("#dropdown-class-example")).click();
        driver.findElement(By.cssSelector("option[value=option3")).click();
        driver.findElement(By.cssSelector("#dropdown-class-example")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));
        driver.quit();
        System.out.println("Done: Dropdown Example");
    }
    @Test
    public void Checkbox_Example() throws InterruptedException {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.findElement(By.cssSelector("input#checkBoxOption1")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));
        driver.findElement(By.cssSelector("input#checkBoxOption2")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));
        driver.findElement(By.cssSelector("input#checkBoxOption1")).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));
        Thread.sleep(1000);
        driver.quit();
        System.out.println("Done: Checkbox Example");
    }
    @Test
    public void Switch_Window_Example() throws InterruptedException {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        String parentWindow = driver.getWindowHandle();
        driver.findElement(By.cssSelector("button#openwindow")).click();

        Set<String> allWindows = driver.getWindowHandles();

        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(parentWindow)) {
                driver.switchTo().window(windowHandle);
                driver.manage().window().maximize();
                Actions act = new Actions(driver);
                act.sendKeys(Keys.END).perform();
                Thread.sleep(1000);
                System.out.println("Title của cửa sổ mới: " + driver.getTitle());
                driver.quit();
                break;
            }
        }
        System.out.println("Done: Switch Window Example");
        driver.quit();
    }

    @Test
    public void Web_Table_Example() throws InterruptedException {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        String parentTab = driver.getWindowHandle();
        System.out.println("Tilte Hien tai: " + driver.getTitle());
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));
        driver.findElement(By.cssSelector("a#opentab.btn-style.class1.class2")).click();
        Set<String> allTab = driver.getWindowHandles();

        for (String tab: allTab) {
            if(!tab.equals(parentTab)) {
                driver.switchTo().window(tab);
                System.out.println("Tilte da chuyen tab: " + driver.getTitle());
                driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));
                Actions act = new Actions(driver);
                act.sendKeys(Keys.END).perform();
                Thread.sleep(100);
                driver.close();
            }
        }
        driver.quit();
     //   System.out.println("Done: Web Table Example");
    }
    @Test
    public void Switch_To_Alert_Example(){
        WebDriver driver;
        driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.findElement(By.cssSelector("input#name")).sendKeys("PHAM THI THANH HOA");
        System.out.println("Done: Switch To Alert Example");
    }
    @Test
    public void Element_Displayed_Example(){
        WebDriver driver;
        driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
    }
    @Test
    public void Web_Table_Fixed_header(){
        WebDriver driver;
        driver = new ChromeDriver();
        driver.get("");
        driver.findElement(By.cssSelector("")).click();
        System.out.println("Done: Web Table Fixed header");
    }
}