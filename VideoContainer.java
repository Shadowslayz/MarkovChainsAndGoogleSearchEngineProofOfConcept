package controller;



import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

public class VideoContainer {
    List<Video> records = new ArrayList<Video>();
    public VideoContainer() throws CsvValidationException, IOException{
        String[] csvs = {"MarkovChainsAndGoogleSearchs\\controller\\src\\main\\java\\controller\\CAvideos.csv", "MarkovChainsAndGoogleSearchs\\controller\\src\\main\\java\\controller\\DEvideos.csv",  "MarkovChainsAndGoogleSearchs\\controller\\src\\main\\java\\controller\\USvideos.csv"};
        for (String csv : csvs) {
            
                try (CSVReader csvReader = new CSVReader(new FileReader(csv));) {
                    boolean firstPass = true;
                    Long index = Long.valueOf(0);
                    String[] values = null;
                    while ((values = csvReader.readNext()) != null && index < 39998) {
                        // System.out.println(csv);
                        // System.out.println(index);
                        // for (String value : values) {
                        //     System.out.print(value + ", ");
                        // }
                        // System.out.println(values.length);
                        if (!firstPass) {
                            if (!Arrays.asList(values).get(0).equals("")){
                                if (values.length == 16){
                                    records.add(new Video(Arrays.asList(values)));
                                }                                
                            }
                        } else {
                            firstPass = false;
                        }
                        index++;
                    }
                }
        }
        
    }
}
