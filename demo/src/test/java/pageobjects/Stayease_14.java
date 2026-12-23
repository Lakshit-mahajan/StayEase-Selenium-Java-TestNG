package pageobjects;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Factory;

import net.bytebuddy.asm.MemberSubstitution.FieldValue;


public class Stayease_14 extends basepageclass{
    public Stayease_09 stay9;
    public String status_before;
    public String status_after;
    public WebDriverWait wait;
    
    public Stayease_14(WebDriver driver){
        super(driver);
        stay9 = new Stayease_09(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(4));
    }

    @FindBy(xpath = "//button[@type='submit']")
    WebElement confirm_booking;

    @FindBy(xpath="//a[text()='My reservations']")
    WebElement my_reservation;

    @FindBy(xpath = "//button[text()='Cancel reservation']")
    WebElement cancel_reservation;

    @FindBy(xpath="//span[@data-testid='reservation-status']")
    WebElement status_reservation;

    @FindBy(id="cancel-reason")
    WebElement select_cancel_reason;

    @FindBy(xpath = "//button[@data-testid='confirm-cancel']")
    WebElement confirm_cancel;

    String confirm_text = "//p[text()='Reservation ID']";




    public void open_url(String url){
        stay9.open_url(url);

    }

    public void select_from_city(String from){
        stay9.select_from_city(from);
    }

    public void select_stay_date(String stay_month,String stay_date){
        stay9.select_stay_date(stay_month, stay_date);
    
    }

    public void click_search(){
        stay9.click_search();
    }



    public void view_rooms(){
        stay9.view_rooms();
    }



    public void select_room(){
        stay9.select_room();
    }

    public void continue_(){
        stay9.continue_();
    }


    public void guest_and_payment_details(String first_name,String last_name,String email,String phone,String estimated_arrival,String card_number,String cvv,String exp){
        stay9.guest_and_payment_details(first_name, last_name, email, phone, estimated_arrival, card_number, cvv, exp);
    }



    public void acceptpolicy(){
        stay9.acceptpolicy();
    }


    public void c_booking(){
        confirm_booking.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(confirm_text)));
    }

    public void my_reservation_click(){
        my_reservation.click();
        status_before = status_reservation.getText();
    }

    public void cancel_reservation_(){
        cancel_reservation.click();
        Select s = new Select(select_cancel_reason);
        s.selectByValue("Change of plans");
        confirm_cancel.click();
        status_after = status_reservation.getText();
        

    }
}