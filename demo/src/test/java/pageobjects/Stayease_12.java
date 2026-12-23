package pageobjects;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Factory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Stayease_12 extends basepageclass{

    public Stayease_01 stay1;
    public WebDriverWait wait;

    public Stayease_12(WebDriver driver){
        super(driver);
        this.stay1 = new Stayease_01(driver);
        wait = new WebDriverWait(driver,Duration.ofSeconds(4));
    }




    // Webelements

    @FindBy(xpath ="//button[text()='Continue to booking']")
    WebElement continue_booking_button;

    @FindBy(xpath ="//input[@id='guest-email']")
    WebElement guest_email;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement cb;

    @FindBy(xpath = "//p[@data-testid='error-guest-email']")
    WebElement email_error;

    String email_id_xpath = "//input[@id='guest-email']";






    // action method

    public void open_url(String url){
        driver.get(url);
    }

    public void select_from_city(String from){
        stay1.select_from_city(from);
    }

    public void select_stay_date(String stay_month,String stay_date){
        stay1.select_stay_date(stay_month,stay_date);
    }

    public void click_search(){
        stay1.click_search();
    }

    public void view_rooms(){
        stay1.view_rooms();
    }

    public void select_room(){
        stay1.select_room();
    }   

    public void continue_to_booking_text(){
        continue_booking_button.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(email_id_xpath)));
    }

    public void enter_email(String email){
        guest_email.sendKeys(email);;
    }

    public void confirm_booking_button(){
        cb.click();
    }

    public String get_error(){
        return email_error.getText();
    }




}