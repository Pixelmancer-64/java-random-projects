package filters;

public class FilterExtractDescription{

    public static String extractNumbers(String line){

        String numbers = line.split(";")[0];
        
        return numbers;
    }
    
}
