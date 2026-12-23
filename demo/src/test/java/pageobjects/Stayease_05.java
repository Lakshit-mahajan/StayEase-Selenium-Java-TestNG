package pageobjects;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.openqa.selenium.support.FindBy;

public class Stayease_05 extends basepageclass {

    public WebDriverWait wait;
    public Actions action;
    public String id;

    public Stayease_05(WebDriver driver){
        super(driver);
        action = new Actions(driver);
    }

    // webelements

    @FindBy(id="city")
    WebElement from_city;

    @FindBy(xpath = "//div[@role='radiogroup']/button")
    List<WebElement> stay_months;

    @FindBy(xpath = "//div[@role='radiogroup']/button/span[2]")
    List<WebElement> stay_date;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement submit_button;

    @FindBy(xpath = "//a[@data-testid='view-rooms-g1']")
    WebElement view_rooms;

    @FindBy(xpath = "//button[text()='Continue to booking']")
    WebElement continue_to_booking_text;

    @FindBy(xpath = "//button[@data-testid='select-room-deluxe']")
    WebElement deluxe_room;

    @FindBy(id="guest-first-name")
    WebElement guest_firstname;
    @FindBy(id="max-price")
    WebElement sliderHandle;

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

    String reservation_id_locator =  "//p[@data-testid='reservation-id']";
    String deluxe_room_locator = "//button[@data-testid='select-room-deluxe']";

    @FindBy(xpath ="//a[text()='My reservations']")
    WebElement click_my_reservations;

    @FindBy(xpath = "//button[text()='Cancel reservation']")
    WebElement cancel_reservation_button;

    @FindBy(id = "cancel-reason")
    WebElement select_reason;

    @FindBy(xpath = "//button[@data-testid='confirm-cancel']")
    WebElement confirm_cancel_button;

    @FindBy(xpath="//span[@data-testid='reservation-status']")
    WebElement reservation_status;


    // action methods


    public void open_url(String url){
        driver.get(url);
    }


    public void select_from_city(String from){
        wait = new WebDriverWait(driver,Duration.ofSeconds(4));
        wait.until(ExpectedConditions.visibilityOfElementLocated((By.id("city"))));
        Select s = new Select(from_city);
        s.selectByValue(from);
    }

    public void select_stay_date(String stay_month,String stay_date){
        boolean isSelected = false;
        try{
        for (WebElement x:stay_months){
            if (x.findElement(By.xpath("span[3]")).getText().equalsIgnoreCase(stay_month)){
                if (x.findElement(By.xpath("span[2]")).getText().equalsIgnoreCase(stay_date)){
                    x.click(); 
                    isSelected= true;
                    break; 
                }
            }
        }
        
        }
        catch(Exception e){
            System.out.println("Error selecting date: " + e.getMessage());

        }
        if (!isSelected) {
             Assert.fail("Date or month is not available");
            }    
    }


    public void click_search(){
        submit_button.click();
    }
      

    public void view_rooms(){

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@data-testid='view-rooms-g1']")));
        view_rooms.click();
        action.scrollByAmount(0, 1000).perform();;
    }

    public void select_room(){
        // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(deluxe_room_locator)));
        deluxe_room.click();
    }

    public void guest_and_payment_details(String first_name,String last_name,String email,String phone,String estimated_arrival,String card_number,String cvv,String exp){

        continue_to_booking_text.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[text()='Guest details & payment']")));
        guest_firstname.sendKeys(first_name);
        guest_lastname.sendKeys(last_name);
        guest_email.sendKeys(email);
        guest_phone.sendKeys(phone);
        Select select_ = new Select(guest_arrival_time);
        select_.selectByValue(estimated_arrival);
        guest_card_number.sendKeys(card_number);
        guest_card_cvv.sendKeys(cvv);
        guest_card_exp.sendKeys(exp);

    }

    public void acceptpolicy(){

        accept_policy.click();

    }

    public void confirmbooking(){
        confirm_booking.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(reservation_id_locator)));
        this.id = reservation_id.getText();
    }

    public void my_reservations(){
        action.moveToElement(click_my_reservations).click().perform();    
    }


    public void cancel_reservation(){

        action.moveToElement(cancel_reservation_button).click().perform();

    }

    public void select_cancel_reason(){
        Select reason = new Select(select_reason);
        reason.selectByValue("Change of plans");
    }

    public void confirm_cancel(){
        confirm_cancel_button.click();

    }

    public String get_reservation_status(){
        return reservation_status.getText();
    }
}