package pageobjects;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Stayease_07 extends  basepageclass{

    public Stayease_01 stay1;
    public WebDriverWait wait;
    public int total_errors;

    public Stayease_07(WebDriver driver){
        super(driver);
        stay1 = new Stayease_01(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(4));
    }


    @FindBy(xpath="//button[@data-testid='continue-booking']")
    WebElement continue_booking_button;

    @FindBy(xpath = "//button[@data-testid='confirm-booking']")
    WebElement confirm_booking_button;

    @FindBy(xpath = "//div[@data-testid='form-errors']")
    WebElement error_summary;

    @FindBy(xpath = "//p[@data-testid='error-guest-first-name']")
    WebElement first_name_error;

    @FindBy(xpath = "//p[@data-testid='error-guest-last-name']")
    WebElement last_name_error;

    @FindBy(xpath = "//p[@data-testid='error-guest-email']")
    WebElement email_error;

    @FindBy(xpath = "//p[@data-testid='error-guest-phone']")
    WebElement phone_error;

    // error-guest-last-name

    String locator_cb = "//button[@data-testid='confirm-booking']";



    public void open_url(String url){
        stay1.open_url(url);
    }

    public void select_from_city(String from){
        stay1.select_from_city(from);
    }

    public void select_stay_date(String stay_month,String stay_date){
        stay1.select_stay_date(stay_month, stay_date);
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

    public void continue_booking(){
        continue_booking_button.click();
    }

    public void confirm_booking(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator_cb)));
        confirm_booking_button.click();
    }

    public int get_errors(){
        if (error_summary.getText().isEmpty() &&
            first_name_error.getText().isEmpty() &&
            last_name_error.getText().isEmpty() &&
            phone_error.getText().isEmpty() &&
            email_error.getText().isEmpty() ){
            total_errors = total_errors +0;
        }
        else{
            total_errors = total_errors +4;
        }
        return  total_errors;
    }



    









}