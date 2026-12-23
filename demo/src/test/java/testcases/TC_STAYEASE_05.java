package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import basetest.basetestclass;
import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import utilities.Jsonreader;
import pageobjects.*;

public class TC_STAYEASE_05 extends basetestclass {

    @Test
    public void test_cancel_a_reservation() throws IOException{

        JsonNode data = Jsonreader.readJson("./src/test/java/test_data_files/Stay_ease_05.json");


        Stayease_05 l = new Stayease_05(driver);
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
        l.confirmbooking(); 
        Boolean id_empty = l.id.isEmpty();
        Assert.assertFalse(id_empty,"id is empty some error occured");
        l.my_reservations();
        l.cancel_reservation();
        l.select_cancel_reason();
        l.confirm_cancel();
        String Status = l.get_reservation_status();
        Assert.assertEquals("Cancelled", Status);
    }
    catch (Exception e){
        Assert.fail("Test failed with exception: " + e.getMessage());
    } 
    }
}

