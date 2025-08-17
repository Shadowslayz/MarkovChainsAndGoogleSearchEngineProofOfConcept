package controller;


import java.util.HashMap;

import java.util.List;
import java.util.Map;


public class MarkovChain{
    int size = 0;
    boolean generateCoefficients;
    //key=id and val=node
    Map<String, MarkovNode>  MarkovNodes= new HashMap<>();
    public void addMarkovNode(Video value, int videoConstructLength){
        //new node
        MarkovNode node = new MarkovNode(value.videoId, value, videoConstructLength);
        //generate probs
        addNewMarkovProbability(node);
        MarkovNodes.put(value.videoId, node);
        size++;
    }
    //sets up probability coefficients for the nodes in the chain (how many people click on the website)
    public void addNewMarkovProbability(MarkovNode node){
        // Random rand = new Random();
        if (size > 0){
            //itterate through aleady generated nodes
            for (Map.Entry<String, MarkovNode> entry : MarkovNodes.entrySet()){
                if (generateCoefficients){ 
                    addNewProb(entry.getValue(), node, 60);
                    addNewProb(node, entry.getValue(), 60);
                } else{
                    addNewProb(entry.getValue(), node, 0);
                    addNewProb(node, entry.getValue(), 0);
                }
            }
        }
        //add self
        addNewProb(node, node, 0);
        //dont need self linkage
        // node.probability.put(0, node.objectID);
    }
    public void addNewProb(MarkovNode node, MarkovNode addedNode, int coefficient){
        node.ProbIDs[node.probSize] = addedNode.objectID;
        if (node == addedNode){
            node.ProbCoefficients[node.probSize] = 0;
        } else {
            node.ProbCoefficients[node.probSize] = coefficient;
        }
        node.probSize++;
    }
    //initializes the chain
    public MarkovChain(List<Video> records, boolean generateCoefficients){
        this.generateCoefficients = generateCoefficients;
        for (Video record : records){
            addMarkovNode(record, records.size());
            if (size % 1000 == 0){
                System.out.println("loading: " + size + "/" + records.size());
            }
        }
        System.out.println("Loading: " + records.size() + "/" + records.size());
    }
    //artificial alteration of probability coefficient
    public void alterProbability(MarkovNode prevNode, MarkovNode nodeClicked){
        //get id based on node and then change coefficient based on actaul node
        if (prevNode != null){
            prevNode.changeProb(nodeClicked.objectID,  1);
        }
    }
    public void alterProbability(MarkovNode prevNode, MarkovNode nodeClicked, int coefficient){
        //get id based on node and then change coefficient based on actaul node
        if (prevNode != null){
            prevNode.changeProb(nodeClicked.objectID,  coefficient);
        }
    }
}
