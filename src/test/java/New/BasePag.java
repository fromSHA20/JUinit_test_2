package New;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class BasePag {

    WebDriver driver;
    //ожидание появление элемента
    WebDriverWait wait;

    By usernamelocator = By.xpath("//input[@id='username']");
    By sobbitbuttenlocator = By.xpath("//button[@type='submit']");
    By userpasswordlocator = By.xpath("//input[@id='password']");
    By klickkredit = By.xpath("//a[@data-testid='nav-кредиты']");
    By klickrashet = By.xpath("//button[@data-testid='standard-loan-continue']");
    By klicklable = By.xpath("//button[@id='occupation-employee']");
    By klicker = By.xpath("//button[@data-testid='loan-step-continue']");
    By dolgkredit = By.xpath("//input[@value='300000']");
    By prodoljit = By.xpath("//button[@data-testid='loan-step-continue']");
    By letkredit = By.xpath("//label[@for='term-84']");
    By end2 = By.xpath("//button[@data-testid='loan-step-continue']");
    By inn = By.xpath("//input[@id='employer']"); // ИНН Ввод
    By mony = By.xpath("//input[@id='primary-income']");


    public BasePag(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void setUsernamelocator(String username) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernamelocator)).sendKeys(username);
    }

    public void setUserpasswordlocator(String userpass) {
        driver.findElement(userpasswordlocator).sendKeys(userpass);
    }

    public void setSobbitbuttenlocator() {
        // driver.findElement(sobbitbuttenlocator).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(sobbitbuttenlocator)).click();
    }

    public void setKlickkredit() {
        // driver.findElement(klickkredit).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(klickkredit)).click();
    }

    public void setKlickrashet() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(klickrashet)).click();
    }

    public void setKlicklable() {
        // driver.findElement(klicklable).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(klicklable)).click();
    }

    public void setKlicker() {
//        driver.findElement(klicker).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(klicker)).click();
    }

    public void setDolgkredit(String element) {
        driver.findElement(dolgkredit).sendKeys(element);
    }

    public void setProdoljit() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(prodoljit)).click();
        //driver.findElement(prodoljit).click();
    }

    public void setLetkredit() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(letkredit)).click();
      //  driver.findElement(letkredit).click();
    }

    public void setEnd2() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(end2)).click();
       // driver.findElement(end2).click();
    }

    public void setInn(String innvvod) {
        driver.findElement(inn).sendKeys(innvvod);
    }

    public void setMony(String mony1) {
        driver.findElement(mony).sendKeys(mony1);
    } // добавить ожидание!



}
