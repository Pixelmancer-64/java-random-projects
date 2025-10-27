package filters;

import java.util.List;

public class FilterGetAverage {
    
    public static double getAvarege(List<Double> numberList){

        Double average = 0.0;
        for(double number: numberList){
            average += number;
        }

        average /= numberList.size();

        return average;
    }
}
