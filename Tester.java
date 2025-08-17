package controller;

import java.io.IOException;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.opencsv.exceptions.CsvValidationException;

public class Tester {
    public static void main(String[] args) throws CsvValidationException, IOException {
        long beforeUsedMem=Runtime.getRuntime().totalMemory()-Runtime.getRuntime().freeMemory();
        VideoContainer videoContainer = new VideoContainer();
        MarkovChain chain = new MarkovChain(videoContainer.records, true);
        // hashtableTest(SearchAlgorithm.searchByTitleSorted("Guava", null, chain));
        // System.out.println(videoContainer.records.size());
        // System.out.println(chain.MarkovNodes.size());
        // printAllValues(videoContainer.records);
        MarkovNode prevPick = null;
        long afterUsedMem=Runtime.getRuntime().totalMemory()-Runtime.getRuntime().freeMemory();
        System.gc();
        boolean cont = true;
        Scanner scan = new Scanner(System.in);
        while (cont){
            print("Search?");
            switch (scan.nextLine().toLowerCase()) {
                case "no":
                    cont = false;
                    break;
                case "yes":
                    print("by what title or tags?");
                    if (scan.nextLine().toLowerCase().equals("title")){
                        print("Enter a search term...");
                        hashtableTest(SearchAlgorithm.searchByTitleSorted(scan.nextLine(), prevPick, chain), scan, prevPick);
                    } else {
                        print("Enter a search term...");
                        hashtableTest(SearchAlgorithm.searchByTag(scan.nextLine(), prevPick, chain), scan, prevPick);
                    }
                    break;
            }   
        }
        System.out.println("Total Memory Usage: " + (afterUsedMem-beforeUsedMem) + "/" + Runtime.getRuntime().totalMemory());
        scan.close();
    }
    public static void print(String nbdfujiasbnfiou){
        System.out.println(nbdfujiasbnfiou);
    }
    public static void hashtableTest(Hashtable<MarkovNode, Double> hashtable, Scanner scan, MarkovNode prevPick){
        System.out.println("Results:");
        int count = 0;
        int nodeIndex = -1;
        MarkovNode[] nodes = new MarkovNode[hashtable.size()];
        for (Map.Entry<MarkovNode, Double> entry : hashtable.entrySet()) {
            count++;
            System.out.println("" + count + ". " + entry.getKey().content.title);
            nodes[count-1] = entry.getKey();
        }
        boolean cont = true;
        while (cont){
            print("Enter a number to select a video, type 'generate vector', or type 'end' to enter new search term: ");
            String input = scan.nextLine();
            switch (input.toLowerCase()) {
                case "generate vector":
                    GenerateVector.generate(hashtable);
                    break;
                case "end":
                    cont = false;
                    break;
                default:
                    nodeIndex = Integer.parseInt(input) - 1;
                    System.out.println("Video ID: " + nodes[nodeIndex].content.videoId);
                    System.out.println("Trending Date: " + nodes[nodeIndex].content.trendingDate);
                    System.out.println("Title: " + nodes[nodeIndex].content.title);
                    System.out.println("Channel Title: " + nodes[nodeIndex].content.channelTitle);
                    System.out.println("Category ID: " + nodes[nodeIndex].content.categoryID);
                    System.out.println("Publish Date: " + nodes[nodeIndex].content.publishDate);
                    System.out.print("Tags: ");
                    for (String tag : nodes[nodeIndex].content.tags) {
                        System.out.print(tag + ", ");
                    }
                    System.out.println();
                    System.out.println("Views: " + nodes[nodeIndex].content.views);
                    System.out.println("Likes: " + nodes[nodeIndex].content.likes);
                    System.out.println("Dislikes: " + nodes[nodeIndex].content.dislikes);
                    System.out.println("Comments: " + nodes[nodeIndex].content.comments);
                    System.out.println("Thumbnail Link: " + nodes[nodeIndex].content.thumbnailLink);
                    System.out.println("Comments Disabled: " + nodes[nodeIndex].content.commentsDisabled);
                    System.out.println("Rating Disabled: " + nodes[nodeIndex].content.ratingDisabled);
                    System.out.println("Video Error Disabled: " + nodes[nodeIndex].content.videoErrorDisabled);
                    System.out.println("Description: " + nodes[nodeIndex].content.description);
                    System.out.println("----------------------------------------------");
                    if (prevPick == null){
                        print("Is there anything else you would like to do? {like, dislike, comment, no}");
                        boolean cont2 = true;
                        while (cont2) {
                            switch(scan.nextLine().toLowerCase()){
                                case "like":
                                    nodes[nodeIndex].content.likes++;
                                    nodes[nodeIndex].content.dislikes++;
                                    break;
                                case "dislike":
                                    nodes[nodeIndex].content.dislikes++;
                                    nodes[nodeIndex].content.likes++;
                                    break;
                                case "comment":
                                    print("Enter a comment: ");
                                    scan.nextLine();
                                    nodes[nodeIndex].content.comments++;
                                    print("Comment Submitted");
                                    break;
                                case "no":
                                    cont2 = false;
                                    break;
                            }
                        }
                    } else {
                        print("Is there anything else you would like to do? {alter probability, like, dislike, comment, no}");
                    }
                    break;
            }
        }
        if (nodeIndex > -1) {
            prevPick = nodes[nodeIndex];
        }
    }

    public static void printAllValues(List<Video> records) { 
        for (Video video : records) {
            System.out.println("Video ID: " + video.videoId);
            System.out.println("Trending Date: " + video.trendingDate);
            System.out.println("Title: " + video.title);
            System.out.println("Channel Title: " + video.channelTitle);
            System.out.println("Category ID: " + video.categoryID);
            System.out.println("Publish Date: " + video.publishDate);
            System.out.print("Tags: ");
            for (String tag : video.tags) {
                System.out.print(tag + ", ");
            }
            System.out.println();
            System.out.println("Views: " + video.views);
            System.out.println("Likes: " + video.likes);
            System.out.println("Dislikes: " + video.dislikes);
            System.out.println("Comments: " + video.comments);
            System.out.println("Thumbnail Link: " + video.thumbnailLink);
            System.out.println("Comments Disabled: " + video.commentsDisabled);
            System.out.println("Rating Disabled: " + video.ratingDisabled);
            System.out.println("Video Error Disabled: " + video.videoErrorDisabled);
            System.out.println("Description: " + video.description);
            System.out.println("----------------------------------------------");
        }
    }
}
