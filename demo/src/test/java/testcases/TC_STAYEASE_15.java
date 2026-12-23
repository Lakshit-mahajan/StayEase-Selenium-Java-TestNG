package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import basetest.basetestclass;
import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import utilities.Jsonreader;
import pageobjects.*;

public class TC_STAYEASE_15 extends basetestclass {

    @Test
    public void test_validation_recovery_at_checkout() throws IOException{

        try {
        
        JsonNode data = Jsonreader.readJson("./src/test/java/test_data_files/Stay_ease_14.json");
        Stayease_15 test_ = new Stayease_15(driver);
        test_.open_url(p.getProperty("url"));
        test_.select_from_city(data.get("from").asText());
        test_.select_stay_date(data.get("stay_month").asText(),data.get("stay_date").asText());
        test_.click_search();
        test_.view_rooms();
        test_.select_room();
        test_.continue_booking();
        test_.confirm_booking();
        test_.check_and_solve_errors(
            data.get("first_name").asText(),
            data.get("last_name").asText(),
            data.get("email").asText(),
            data.get("phone").asText(),
            data.get("estimated_arrival").asText(),
            data.get("card_number").asText(),
            data.get("cvv").asText(),
            data.get("exp").asText()
        );
        test_.check_confirmation_();
    }
    catch (Exception e){
        Assert.fail("Test failed with exception: " + e.getMessage());
    }
    }

}