import java.util.ArrayList;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        HashMap<String, ArrayList<SWSystem>> systems =
                SWSystemData.getAllSystems();

        ArrayList<SWSystem> webSystems = systems.get("Web");

        SWSystem shop = webSystems.get(0);

    
        shop.getDimensions().get(0).getCriteria().get(0).setMeasuredValue(94);
        shop.getDimensions().get(0).getCriteria().get(1).setMeasuredValue(91);

       
        shop.getDimensions().get(1).getCriteria().get(0).setMeasuredValue(99.2);
        shop.getDimensions().get(1).getCriteria().get(1).setMeasuredValue(2.1);

        shop.printReport();
    }
}