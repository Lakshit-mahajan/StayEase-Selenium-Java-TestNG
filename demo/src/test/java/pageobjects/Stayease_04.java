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

public class Stayease_04 extends basepageclass{

    public Stayease_01 stay1;
    public WebDriverWait wait;
    public String id;

    public Stayease_04(WebDriver driver){
        super(driver);
        this.stay1 = new Stayease_01(driver);
        wait = new WebDriverWait(driver,Duration.ofSeconds(4));
    }




    // Webelements

    @FindBy(xpath ="//button[text()='Continue to booking']")
    WebElement continue_booking_button;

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
    WebElement card_number_input;

    @FindBy(xpath = "//span[text()='Pay at hotel']")
    WebElement pay_at_hotel_button;

    @FindBy(xpath ="//p[@data-testid='reservation-id']")
    WebElement reservation_id;

    String reservation_id_locator= "//p[@data-testid='reservation-id']";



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
    }

    public void guest_and_payment_details(String first_name,String last_name,String email,String phone,String estimated_arrival){

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Guest details & payment']")));
        guest_firstname.sendKeys(first_name);
        guest_lastname.sendKeys(last_name);
        guest_email.sendKeys(email);
        guest_phone.sendKeys(phone);
        Select select_ = new Select(guest_arrival_time);
        select_.selectByValue(estimated_arrival);
    }

    public void pay_at_hotel_button_click(){
        pay_at_hotel_button.click();
    }


    public Boolean card_number_is_visible(){

        try{
            if (card_number_input.isDisplayed()){
            return true;
            }
        }
        catch (Exception e){
            return false;
        }
        return false;
    }

    public void accept_terms(){
        stay1.acceptpolicy();
    }

    public void click_confirm_booking(){
        stay1.confirmbooking();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(reservation_id_locator)));
        this.id = reservation_id.getText();
    }


}