package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import basetest.basetestclass;
import pageobjects.Stayease_12;
import pageobjects.Stayease_13;

import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import utilities.Jsonreader;

public class TC_STAYEASE_13 extends basetestclass{

    @Test
    public void test_search_filter_book_hotel() throws IOException{

        JsonNode data = Jsonreader.readJson("./src/test/java/test_data_files/Stay_ease_12.json");
        try{
        Stayease_13 test_ = new Stayease_13(driver);
        test_.open_url(p.getProperty("url"));
        test_.select_from_city(data.get("from").asText());
        test_.select_stay_date(data.get("stay_month").asText(),data.get("stay_date").asText());
        test_.increase_night_click();
        test_.click_search();
        test_.select_5_star();
        test_.sort_price_low_to_high();
        test_.select_Palm_groove(data.get("hotel_name").asText());
        test_.select_deluxe_room();
        test_.confirm_booking();
        test_.guest_and_payment_details(
            data.get("first_name").asText(),
            data.get("last_name").asText(),
            data.get("email").asText(),
            data.get("phone").asText(),
            data.get("estimated_arrival").asText(),
            data.get("card_number").asText(),
            data.get("cvv").asText(),
            data.get("exp").asText()
        );
        test_.accept_policy();
        test_.c_booking();

        String room = test_.check_room();

        String reservation_id = test_.check_reservation_id();
        String l = reservation_id.substring(0, 2);
        Assert.assertEquals("SE", l);
        Assert.assertEquals("Deluxe Room", room);
    }
    catch (Exception e){
        Assert.fail("Test failed with exception: " + e.getMessage());
    }
    }
}