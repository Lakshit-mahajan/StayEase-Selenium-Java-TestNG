package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import basetest.basetestclass;
import pageobjects.Stayease_02;

import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import utilities.Jsonreader;

public class TC_STAYEASE_02 extends basetestclass {


@Test
public void test_filter_and_sort_results() throws IOException{

    JsonNode data = Jsonreader.readJson("./src/test/java/test_data_files/Stay_ease_02.json");

    Stayease_02 stay2 = new Stayease_02(driver);
    try{
    stay2.open_url(p.getProperty("url"));
    stay2.select_from_city(data.get("from").asText());
    stay2.select_stay_date(data.get("stay_month").asText(),data.get("stay_date").asText());
    stay2.click_search();
    stay2.select_5_star();
    stay2.lower_max_price();
    stay2.sort_price_low_to_high();
    stay2.add_amenity();
    stay2.get_price();
    int c1 =  stay2.count_before_modification;
    int c2 = stay2.count_after_modification;
    Assert.assertNotEquals(c1,c2);
    Assert.assertEquals(stay2.list1, stay2.list2);
    }
    catch (Exception e){
         Assert.fail("Test failed with exception: " + e.getMessage());
    }
}
}
