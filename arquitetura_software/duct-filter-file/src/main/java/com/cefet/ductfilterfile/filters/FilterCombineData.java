package filters;
import java.util.List;

public class FilterCombineData {
    
    public static String combineData(String description, List<Double> numberList, StatusEnum status){

        return description + "|" + numberList.toString() + "|" + status.getText();
    }
}
