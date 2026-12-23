package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import basetest.basetestclass;
import pageobjects.Stayease_03;
import pageobjects.Stayease_04;
import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import com.google.gson.stream.JsonReader;

import utilities.Jsonreader;

public class TC_STAYEASE_04 extends basetestclass{

    @Test
    public void test_Pay_at_hotel() throws IOException{

        JsonNode data = Jsonreader.readJson("./src/test/java/test_data_files/Stay_ease_04.json");

        Stayease_04 test_  = new Stayease_04(driver);
        try{
        test_.open_url(p.getProperty("url"));
        test_.select_from_city(data.get("from").asText());
        test_.select_stay_date(data.get("stay_month").asText(),data.get("stay_date").asText());
        test_.click_search();
        test_.view_rooms();
        test_.select_room();
        test_.continue_to_booking_text();
        test_.guest_and_payment_details(data.get("first_name").asText(),
                                        data.get("last_name").asText(),
                                        data.get("email").asText(),
                                        data.get("phone").asText(),
                                        data.get("estimated_arrival").asText());

        test_.pay_at_hotel_button_click();
        Boolean status = test_.card_number_is_visible();
        test_.accept_terms();
        test_.click_confirm_booking();
        Assert.assertFalse(status);
        Assert.assertNotNull(test_.id);
        }

        catch (Exception e){

            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }
}