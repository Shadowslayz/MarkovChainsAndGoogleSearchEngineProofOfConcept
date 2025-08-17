package controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URL;
import java.util.Hashtable;
import java.util.ResourceBundle;

import com.opencsv.exceptions.CsvValidationException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class PrimaryController {
    @FXML
    private ResourceBundle resources;
    @FXML
    private URL location;

    @FXML
    private Button btnSearch;
    @FXML
    private AnchorPane scrnMain;

    @FXML
    private ScrollPane scrollingWindow;

    @FXML
    private TextField txtSearch;
    static VideoContainer videos;
    MarkovNode prevNode = null;
    public PrimaryController() throws FileNotFoundException, IOException, CsvValidationException {
        videos = new VideoContainer();
    }
   
    MarkovChain markovChain = new MarkovChain(videos.records, false);


    public void generateImaging(Hashtable<MarkovNode, Double> videos){

    }
    boolean searchByTitle = true;
    @FXML
    void activateBtnSearch(ActionEvent event) {
        Hashtable<MarkovNode, Double> videosToBeDisplayed;
        if (searchByTitle){
            videosToBeDisplayed = SearchAlgorithm.searchByTitleSorted(txtSearch.getText(), prevNode, markovChain);
        } else {
            videosToBeDisplayed = SearchAlgorithm.searchByTag(txtSearch.getText(), prevNode, markovChain);
        }
        
        generateImaging(videosToBeDisplayed);
    }

    @FXML
    void btnToggleSource(ActionEvent event) {
        //swap betweeen Title and Tags
        if (this.searchByTitle == true){
            this.searchByTitle = false;
        } else {
            this.searchByTitle = true;
        }
    }
    @FXML
    public void videoClick(ActionEvent event){

        //set prevNode at end... do everthing else first
    }
}
