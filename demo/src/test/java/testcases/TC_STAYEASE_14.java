package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import basetest.basetestclass;
import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import utilities.Jsonreader;
import pageobjects.*;

public class TC_STAYEASE_14 extends basetestclass {

    @Test
    public void test_book_and_cancel() throws IOException{

        JsonNode data = Jsonreader.readJson("./src/test/java/test_data_files/Stay_ease_13.json");


        Stayease_14 l = new Stayease_14(driver);
        try{
        l.open_url(p.getProperty("url"));
        l.select_from_city(data.get("from").asText());
        l.select_stay_date(data.get("stay_month").asText(),data.get("stay_date").asText());
        l.click_search();
        l.view_rooms();
        l.select_room();
        l.guest_and_payment_details(
            data.get("first_name").asText(),
            data.get("last_name").asText(),
            data.get("email").asText(),
            data.get("phone").asText(),
            data.get("estimated_arrival").asText(),
            data.get("card_number").asText(),
            data.get("cvv").asText(),
            data.get("exp").asText()
        );
        l.acceptpolicy();
        l.c_booking(); 
        l.my_reservation_click();
        l.cancel_reservation_();

        String before = l.status_before;
        String after = l.status_after;
        Assert.assertEquals("Confirmed", before);
        Assert.assertEquals("Cancelled", after);
    }
    catch (Exception e){
        Assert.fail("Test failed with exception: " + e.getMessage());
    } 
    }
}