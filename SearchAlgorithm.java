package controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import me.xdrop.fuzzywuzzy.*;;

public class SearchAlgorithm {
    //Search Algorithm Steps


    // /image positioning
    // every 100 in height
    // new image and stats with name likes and dislikes


    // /searching



    // priotities:
    // set as 75% of prob fuzzy
    // sort out likely videos based on text--
    // split in 2 higher and lower tier  (prioritize closer videos)
    // sort 
    // comments = 15
    // views = 1
    // likes = 10
    // dislikes = -5

    // //other 50%
    // if has higher overall priority on click goes to top 

    // x*
    // y/50+
    // -----
    // prob

    // sort

    private static int searchTermSimilarityPercentage = 70;
    // display
    //returns array of video nodes and their probabilities
    //if even prioritze greater overall statistics
    public static Hashtable<MarkovNode, Double> searchByTitleSorted(String searchTerm, MarkovNode prevClick,MarkovChain chain){
        ArrayList<Double> overallProbabilities = new ArrayList<>();
        //get average-- use to get fractional probability
        ArrayList<Double> relativeProbabilityCoefficient = new ArrayList<>();
        ArrayList<Double> clickProbabilityCoefficient = new ArrayList<>();
        ArrayList<MarkovNode> nodes = new ArrayList<>();
        Double maxProb = 0.0;
        Double totalClickCoefficient = 0.0;
        for (Map.Entry<String, MarkovNode> entry : chain.MarkovNodes.entrySet()){
            if (FuzzySearch.partialRatio(searchTerm, entry.getValue().content.title) > searchTermSimilarityPercentage) {
                //grab proability coefficients and nodes
                nodes.add(entry.getValue());
                double probCoefficient = Double.valueOf((entry.getValue().content.comments*15) + (entry.getValue().content.views) + (entry.getValue().content.likes*10) + (entry.getValue().content.dislikes*-5));
                relativeProbabilityCoefficient.add(probCoefficient);
                if (maxProb < probCoefficient){
                    maxProb = probCoefficient;
                }
            }
        }
        if (prevClick!= null){
            for (int x = 0; x < nodes.size(); x++){
                Double coefficitent = Double.valueOf(prevClick.probabilityGet(nodes.get(x).objectID));
                clickProbabilityCoefficient.add(coefficitent);
                totalClickCoefficient += coefficitent;
            }
            for (int x = 0; x < relativeProbabilityCoefficient.size(); x++){
                Double coefficient = relativeProbabilityCoefficient.get(x)/maxProb;
                Double clickCoefficient = clickProbabilityCoefficient.get(x)/totalClickCoefficient;
                overallProbabilities.add((coefficient+clickCoefficient)/2);
            }
        } else {
            for (int x = 0; x < relativeProbabilityCoefficient.size(); x++){
                overallProbabilities.add(relativeProbabilityCoefficient.get(x)/maxProb);
            }
        }
        Hashtable<MarkovNode, Double> videosWProb = new Hashtable<>();
        for (int x = 0; x < relativeProbabilityCoefficient.size(); x++){
            videosWProb.put(nodes.get(x), overallProbabilities.get(x));
        }
        return sortHashtableByValueNumeric(videosWProb);
        }
    public static Hashtable<MarkovNode, Double> searchByTag(String searchTerm, MarkovNode prevClick, MarkovChain chain){
        ArrayList<Double> overallProbabilities = new ArrayList<>();
        //get average-- use to get fractional probability
        ArrayList<Double> relativeProbabilityCoefficient = new ArrayList<>();
        ArrayList<Double> clickProbabilityCoefficient = new ArrayList<>();
        ArrayList<MarkovNode> nodes = new ArrayList<>();
        Double maxProb = 0.0;
        Double totalClickCoefficient = 0.0;
        for (Map.Entry<String, MarkovNode> entry : chain.MarkovNodes.entrySet()){
            boolean pass = false;
            for (String tag : entry.getValue().content.tags){
                if (FuzzySearch.partialRatio(searchTerm,tag) > searchTermSimilarityPercentage){
                    pass = true;
                }
            }
            if (pass){
                //grab proability coefficients and nodes
                nodes.add(entry.getValue());
                double probCoefficient = Double.valueOf((entry.getValue().content.comments*15) + (entry.getValue().content.views) + (entry.getValue().content.likes*10) + (entry.getValue().content.dislikes*-5));
                relativeProbabilityCoefficient.add(probCoefficient);
                if (maxProb < probCoefficient){
                    maxProb = probCoefficient;
                }
            }
        }
        if (prevClick!= null){
            for (int x = 0; x < nodes.size(); x++){
                Double coefficitent = Double.valueOf(prevClick.probabilityGet(nodes.get(x).objectID));
                clickProbabilityCoefficient.add(coefficitent);
                totalClickCoefficient += coefficitent;
            }
            for (int x = 0; x < relativeProbabilityCoefficient.size(); x++){
                Double coefficient = relativeProbabilityCoefficient.get(x)/maxProb;
                Double clickCoefficient = clickProbabilityCoefficient.get(x)/totalClickCoefficient;
                overallProbabilities.add((coefficient+clickCoefficient)/2);
            }
        } else {
            for (int x = 0; x < relativeProbabilityCoefficient.size(); x++){
                overallProbabilities.add(relativeProbabilityCoefficient.get(x)/maxProb);
            }
        }
        Hashtable<MarkovNode, Double> videosWProb = new Hashtable<>();
        for (int x = 0; x < relativeProbabilityCoefficient.size(); x++){
            videosWProb.put(nodes.get(x), overallProbabilities.get(x));
        }
        return sortHashtableByValueNumeric(videosWProb);
    }
    public static Hashtable<MarkovNode, Double> sortHashtableByValueNumeric(Hashtable<MarkovNode, Double> hashtable) {
        List<Map.Entry<MarkovNode, Double>> list = new ArrayList<>(hashtable.entrySet());

        // Sort the list based on values numerically
        Collections.sort(list, new Comparator<Map.Entry<MarkovNode, Double>>() {
            @Override
            public int compare(Map.Entry<MarkovNode, Double> o1, Map.Entry<MarkovNode, Double> o2) {
                return Double.compare(o1.getValue(), o2.getValue());
            }
        });

        // Create a new hashtable to store the sorted entries
        Hashtable<MarkovNode, Double> sortedHashtable = new Hashtable<>();

        // Add elements to the sorted hashtable in the sorted order
        for (Map.Entry<MarkovNode, Double> entry : list) {
            sortedHashtable.put(entry.getKey(), entry.getValue());
        }

        // Return the sorted hashtable
        return sortedHashtable;
    }

}
