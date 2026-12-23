package pageobjects;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class Stayease_09 extends  basepageclass{

    public Stayease_05 stay5;
    public String id;

    public Stayease_09(WebDriver driver) {
        super(driver);
        stay5 = new Stayease_05(driver);
    }


    @FindBy(xpath = "//p[@data-testid='reservation-id']")
    WebElement reservation_id;

    @FindBy(xpath = "//button[@data-testid='confirm-cancel']")
    WebElement cancel_reservation_button;

    @FindBy(xpath = "//p[@data-testid='error-cancel-reason']")
    WebElement actual_error;

    public void open_url(String url){
        stay5.open_url(url);

    }

    public void select_from_city(String from){
        stay5.select_from_city(from);
    }

    public void select_stay_date(String stay_month,String stay_date){
        stay5.select_stay_date(stay_month, stay_date);
    
    }

    public void click_search(){
        stay5.click_search();
    }



    public void view_rooms(){
        stay5.view_rooms();
    }



    public void select_room(){
        stay5.select_room();
    }

    public void continue_(){
        driver.findElement(By.xpath("//button[text()='Continue to booking']"));
    }



    public void guest_and_payment_details(String first_name,String last_name,String email,String phone,String estimated_arrival,String card_number,String cvv,String exp){
        stay5.guest_and_payment_details(first_name, last_name, email, phone, estimated_arrival, card_number, cvv, exp);
    }



    public void acceptpolicy(){
        stay5.acceptpolicy();
    }


    public void confirmbooking(){

    stay5.confirmbooking();
    this.id = reservation_id.getText();
}


    public void my_reservations(){
        stay5.my_reservations();
    }


    public void cancel_reservation(){
        stay5.cancel_reservation();
    }

    public void cancel_reservation_without_reason(){
        cancel_reservation_button.click();
    }

    public String expected_error(){
        return "Select a reason";
    }

    public String get_error(){
        return actual_error.getText();
    }
}