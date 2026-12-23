package pageobjects;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Stayease_15 extends  basepageclass{

    public Stayease_07 stay7;
    public WebDriverWait wait;

    public Stayease_15(WebDriver driver){
        super(driver);
        wait = new WebDriverWait(driver,Duration.ofSeconds(4));
        stay7= new Stayease_07(driver);
    }


    @FindBy(xpath="//button[@data-testid='continue-booking']")
    WebElement continue_booking_button;

    @FindBy(xpath = "//button[@data-testid='confirm-booking']")
    WebElement confirm_booking_button;

    @FindBy(xpath = "//div[@data-testid='form-errors']")
    WebElement error_summary;

     @FindBy(id="guest-first-name")
    WebElement guest_firstname;

    @FindBy(id="guest-last-name")
    WebElement guest_lastname;

    @FindBy(id="guest-email")
    WebElement guest_email;

    @FindBy(id="guest-phone")
    WebElement guest_phone;

    @FindBy(id="arrival-time")
    WebElement guest_arrival_time;

    @FindBy(id="card-number")
    WebElement guest_card_number;

    @FindBy(id="card-cvv")
    WebElement guest_card_cvv;

    @FindBy(id="card-expiry")
    WebElement guest_card_exp;

    @FindBy(id="accept-policy")
    WebElement accept_policy;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement confirm_booking;

    @FindBy(xpath = "//p[@data-testid='reservation-id']")
    WebElement reservation_id;

    String locator_cb = "//button[@data-testid='confirm-booking']";
    String xpath_error_summary = "//div[@data-testid='form-errors']";
    String reservation_id_xpath ="//p[@data-testid='reservation-id']";


    public void open_url(String url){
        stay7.open_url(url);
    }

    public void select_from_city(String from){
        stay7.select_from_city(from);
    }

    public void select_stay_date(String stay_month,String stay_date){
        stay7.select_stay_date(stay_month, stay_date);
    }

    public void click_search(){
        stay7.click_search();
    }

    public void view_rooms(){

        stay7.view_rooms();
    }

    public void select_room(){
        stay7.select_room();
    }

    public void continue_booking(){
        continue_booking_button.click();
    }

    public void confirm_booking(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(locator_cb)));
        confirm_booking_button.click();
    }

    public void check_and_solve_errors(String first_name,String last_name,String email,String phone,String estimated_arrival,String card_number,String cvv,String exp){

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath_error_summary)));
        System.out.println(error_summary.getText());
        if (error_summary.getText().equals("Please fix 9 errors below.")){
         guest_firstname.sendKeys(first_name);
         confirm_booking.click();
        
        if (error_summary.getText().equals("Please fix 8 errors below.")){
         guest_lastname.sendKeys(last_name);
         confirm_booking.click();
        }

        if (error_summary.getText().equals("Please fix 7 errors below.")){
         guest_email.sendKeys(email);
         confirm_booking.click();
        }
        if (error_summary.getText().equals("Please fix 6 errors below.")){
         guest_phone.sendKeys(phone);
         confirm_booking.click();
        }
        if (error_summary.getText().equals("Please fix 5 errors below.")){
         Select arrival_time = new Select(guest_arrival_time);
         arrival_time.selectByValue(estimated_arrival);
         confirm_booking.click();
        }
        if (error_summary.getText().equals("Please fix 4 errors below.")){
         guest_card_number.sendKeys(card_number);
         confirm_booking.click();
        }
        if (error_summary.getText().equals("Please fix 3 errors below.")){
         guest_card_cvv.sendKeys(cvv);
         confirm_booking.click();
        }
        if (error_summary.getText().equals("Please fix 2 errors below.")){
         guest_card_exp.sendKeys(exp);
         confirm_booking.click();
        }
        if (error_summary.getText().equals("Please fix 1 error below.")){
            accept_policy.click();
            confirm_booking.click();
        }
    }
}

    public String check_confirmation_(){
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(reservation_id_xpath)));
            return reservation_id.getText();
    }  
    }
