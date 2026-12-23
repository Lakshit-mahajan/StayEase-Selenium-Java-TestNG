package testcases;
import org.testng.Assert;
import org.testng.annotations.Test;
import basetest.basetestclass;
import pageobjects.Stayease_03;
import java.io.IOException;
import com.fasterxml.jackson.databind.JsonNode;
import com.google.gson.stream.JsonReader;

import utilities.Jsonreader;

public class TC_STAYEASE_03 extends basetestclass {

    @Test
    public void test_add_ons_update_price_summary() throws IOException{

        JsonNode data = Jsonreader.readJson("./src/test/java/test_data_files/Stay_ease_03.json");

        
        Stayease_03 stay3 = new Stayease_03(driver);
        try{
        stay3.open_url(p.getProperty("url"));
        stay3.select_from_city(data.get("from").asText());
        stay3.select_stay_date(data.get("stay_month").asText(),data.get("stay_date").asText());
        stay3.click_search();
        stay3.view_rooms();
        stay3.select_room();
        stay3.add_on_breakfast();
        stay3.add_on_airport_pickup();
        Assert.assertTrue(stay3.tax_after>stay3.tax_before);
        Assert.assertTrue(stay3.price_after>stay3.price_before);
    }
    catch(Exception e){
         Assert.fail("Test failed with exception: " + e.getMessage());
    }
}
}


    
