package filters;

import java.util.ArrayList;
import java.util.List;

public class FilterExtractNumbers{

    public static List<Double> extractNumbers(String line){

        List<Double> numberList = new ArrayList<>();
         
        String[] numbers = line.split(" ");
        
        for(int i = 1; i < numbers.length; i++){
            numberList.add(Double.parseDouble(numbers[i]));
        }

        return numberList;
    }
    
}
