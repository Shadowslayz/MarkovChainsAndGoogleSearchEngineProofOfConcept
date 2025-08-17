package controller;

import java.util.Hashtable;

public class GenerateVector{
    public static void generate(Hashtable<MarkovNode, Double> table){
        MarkovNode[] nodes = table.keySet().toArray(new MarkovNode[table.size()]);
        Integer[][] nodeprob = new Integer[nodes.length][nodes.length];
        for (int i = 0; i < nodes.length; i++){
            for (int j = 0; j < nodes.length; j++){
                //test
                // System.out.println(nodes[i].probabilityGet(nodes[j].objectID, nodes[i].objectID));
                nodeprob[i][j] =  nodes[i].probabilityGet(nodes[j].objectID, nodes[i].objectID);
            }
        }
        //calculate probs as decimal
        Double[][] colrowDeci = new Double[nodes.length][nodes.length];

        for (int i = 0; i < nodes.length; i++){
            int totalCoefficient = 0;
            for (int j = 0; j < nodes.length; j++){
                totalCoefficient += nodeprob[i][j];
            }
            for (int j = 0; j < nodes.length; j++){
                //testing
                //y zero
                // System.out.println(colrow[i][j]);
                if (Double.valueOf(nodeprob[i][j]) != 0){

                    
                    //chjange this thing it might the issue idk yyyy it not working

                    colrowDeci[i][j] = Double.valueOf(nodeprob[i][j]) / Double.valueOf(totalCoefficient);  
                    // System.out.println(colrowDeci[i][j]);
                } else {
                    colrowDeci[i][j] = 0D;
                }
                
            }
        }
        printArray(colrowDeci, nodes);
    }
    public static void printArray(Integer[][] array, MarkovNode[] nodes) {
        // Print the array with aligned columns
        System.out.print("Column Order: ");
        for (MarkovNode node: nodes) {
            System.out.print(node.content.title + ", ");
        }
        System.out.println();
        System.out.println("Vector Contents:");
        for (Integer[] row : array) {
            for (Integer value : row) {
                System.out.printf("%4d", value);
            }
            System.out.println();
        }
    }
    public static void printArray(Double[][] array, MarkovNode[] nodes) {
        String[][] finalthing = new String[array.length][array[0].length];
        // Print the array with aligned columns
        System.out.print("Column Order: ");
        for (MarkovNode node: nodes) {
            System.out.print(node.content.title + ", ");
        }
        System.out.println();
        System.out.println("Vector Contents:");
        for(int i = 0; i < array.length; i++){
            for(int j = 0; j < array[i].length; j++){
                // System.out.println(array[i][j] + " ");
                String oooo;
                if (String.valueOf(array[i][j]).length() > 5){
                    oooo = String.valueOf(array[i][j]).substring(0, 5);
                } else {
                    oooo = String.valueOf(array[i][j]);
                }
                finalthing[i][j] = oooo;
            }
        }
        displayStringArray(finalthing);
    }
    public static void displayStringArray(String[][] array) {
        int numRows = array.length;
        int numCols = array[0].length;
        
        // Find the maximum width of each column
        int[] colWidths = new int[numCols];
        for (int col = 0; col < numCols; col++) {
            int maxWidth = 0;
            for (int row = 0; row < numRows; row++) {
                maxWidth = Math.max(maxWidth, array[row][col].length());
            }
            colWidths[col] = maxWidth;
        }
        
        // Display the array
        for (int row = 0; row < numRows; row++) {
            for (int col = 0; col < numCols; col++) {
                // Add padding to align columns
                String paddedValue = padRight(array[row][col], colWidths[col] + 2);
                System.out.print(paddedValue);
            }
            System.out.println(); // Move to the next row
        }
    }
    
    // Helper method to pad a string to a specified width
    private static String padRight(String s, int width) {
        return String.format("%-" + width + "s", s);
    }
}