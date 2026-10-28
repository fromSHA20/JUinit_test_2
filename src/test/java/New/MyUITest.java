package New;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MyUITest {
       BasePag basePag;

    @BeforeEach()
    public void setup(){
      basePag = new BasePag(new EdgeDriver());

    }
    @Test
    public void myUI(){
        basePag.driver.get("https://demoqa.ru/bank/login");
        basePag.driver.manage().window().maximize();
        //ввод логина
        basePag.setUsernamelocator("testuser");
        //ввод пасс
        basePag.setUserpasswordlocator("password");
        //cklick_вход
        basePag.setSobbitbuttenlocator();
        //клин на кнопку кредит
        basePag.setKlickkredit();
        //клик на кнопку кредита
        basePag.setKlickrashet();
        // вторая вкладка выбор
        basePag.setKlicklable();
        basePag.setKlicker();
        basePag.setDolgkredit("0");
        basePag.setProdoljit();
        basePag.setLetkredit();
        basePag.setEnd2();
        basePag.setInn("1553245605");
        basePag.setMony("345000");


    }
//        @Test // Тест для выбора календаря
//        public void testkollendar() throws InterruptedException {
//        driver.get("https://demoqa.com/automation-practice-form");
//        Thread.sleep(5000);
//        By dateofBirth = By.xpath("//input[@id='dateOfBirthInput']");
//        WebElement element = driver.findElement(dateofBirth);
//        element.click();
//        By dataselect = By.xpath("//input[@select='react-datepicker__month-select']");
//        WebElement element1 = driver.findElement(dataselect);
//        Select select = new Select(element1);
//        select.deselectByVisibleText("September");
//
//        //заполнить текст First name
//        By firstname = By.xpath("//input['@firstName.mr-sm']");
//        WebElement element2 = driver.findElement(firstname);
//        element2.sendKeys("Konstantin");
//
//        }


}