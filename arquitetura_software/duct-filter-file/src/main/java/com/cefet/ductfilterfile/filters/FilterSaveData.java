package filters;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;

public class FilterSaveData {
    
    public static void saveData(String[] data) throws IOException{

        File fout = new File("output.txt");
        FileOutputStream fileOutputStream = new FileOutputStream(fout);
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream));

        for(String string : data){
            bufferedWriter.write(string);
            bufferedWriter.newLine();
        }

        bufferedWriter.close();
    }
}
