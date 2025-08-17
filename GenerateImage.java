package controller;

public class GenerateImage {
    Long posy = Long.valueOf(100);
    final Long posydifferential = Long.valueOf(100);
    final Long posx = Long.valueOf(30);
    public void generateNewImage(MarkovNode node) {
        posy += posydifferential;
    }
}
