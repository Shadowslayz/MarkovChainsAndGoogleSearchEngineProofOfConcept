package controller;


public class MarkovNode {
    String objectID;
    Video content;
    int probSize = 0;
    //long = id, long = prob coefficient
    String[] ProbIDs;
    Integer[] ProbCoefficients;
    public MarkovNode(String objectID, Video content, int arrayLength) {
        this.ProbIDs = new String[arrayLength];
        this.ProbCoefficients = new Integer[arrayLength];
        this.objectID = objectID;
        this.content = content;
    }
    public void changeProb(String id, int difference){
        //search for id
        for (int i = 0; i < probSize; i++){
            if (ProbIDs[i].equals(id)){
                ProbCoefficients[i] += difference;
            }
        }
    }
    public int probabilityGet(String id, String verify){
        //search for id
        if (!(id==verify)){
            for (int i = 0; i < probSize; i++){
                if (ProbIDs[i].equals(id)){
                    return ProbCoefficients[i];
                }
            }            
        }

        return 0;
    }
    public int probabilityGet(String id){
        //search for id

            for (int i = 0; i < probSize; i++){
                if (ProbIDs[i].equals(id)){
                    return ProbCoefficients[i];
                }
            }            


        return 0;
    }

}
