package controller;

import java.util.List;

public class Video {
    String videoId;
    String trendingDate;
    String title;
    String channelTitle;
    Long categoryID;
    String publishDate;
    String[] tags;
    Long views;
    Long likes;
    Long dislikes;
    Long comments;
    String thumbnailLink;
    boolean commentsDisabled;
    boolean ratingDisabled;
    boolean videoErrorDisabled;
    String description;
    public Video(List<String> list){
        videoId = list.get(0);
        this.trendingDate = list.get(1);
        this.title = list.get(2);
        this.channelTitle = list.get(3);
        this.categoryID = testIDSet(list.get(4));
        this.publishDate = list.get(5);
        String delimiter = "\"|\"";
        this.tags = list.get(6).split(delimiter);
        //tag test
        // System.out.println(list.get(6));
        // System.out.println("tags: " + tags.length);
        // for (String tag : tags) {
        //     System.out.print(tag + ", ");
        // }
        // System.out.println();
        this.views = testNUmberSet(list.get(7));
        this.likes = testNUmberSet(list.get(8));
        this.dislikes = testNUmberSet(list.get(9));
        this.comments = testNUmberSet(list.get(10));
        this.thumbnailLink = list.get(11);
        this.commentsDisabled = Boolean.parseBoolean(list.get(12).toLowerCase());
        this.ratingDisabled = Boolean.parseBoolean(list.get(13).toLowerCase());
        this.videoErrorDisabled = Boolean.parseBoolean(list.get(14).toLowerCase());
        this.description = list.get(15);    
    }
    public Long testNUmberSet(String gotten){
        // System.out.println(gotten);
        if (gotten != ""){
            return Long.parseLong(gotten);
        } else {
            return 0L;
        }
        // System.out.println(local);
    }
    public Long testIDSet(String gotten){
        // System.out.println(gotten);
        if (gotten != ""){
            return Long.parseLong(gotten);
        } else {
            return null;
        }
        // System.out.println(local);
    }
}
