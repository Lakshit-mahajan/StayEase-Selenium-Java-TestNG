package pageobjects;
import java.time.Duration;
import org.apache.commons.lang3.time.DurationUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Stayease_08 extends  basepageclass{

    public Stayease_01 stay1;
    public WebDriverWait wait;

    public Stayease_08(WebDriver driver){
        super(driver);
        stay1 = new Stayease_01(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(4));
    }


    @FindBy(xpath = "//button[@data-testid='continue-booking']")
    WebElement continue_booking_button;

    @FindBy(id="guest-phone")
    WebElement phone;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement cb;

    @FindBy(xpath = "//p[@data-testid='error-guest-phone']")
    WebElement phone_error;

    String cb_page = "//button[@type='submit']";




    // action methods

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


    public void enter_invalid_phone(String phone_number){

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(cb_page)));
        phone.sendKeys(phone_number);

    }

    public String expected_error(){
        return "Phone must be 10 digits";
    }

    public void confirm_booking(){
        cb.click();
    }

    public String get_error(){
        String actual_error = phone_error.getText();
        return actual_error;
    }









}