package com.example.demm;

public class Card {

    private String suite;
    private int value;
    private String cardImageView;

    public Card(String suite, int value) {
        this.suite = suite;
        this.value = value;
        this.cardImageView = generateCardImageName();
    }

    private String generateCardImageName() {
        String faceCardName;

        switch (value) {
            case 11:
                faceCardName = "Jack";
                break;
            case 12:
                faceCardName = "Queen";
                break;
            case 13:
                faceCardName = "King";
                break;
            case 14:
                faceCardName = "Ace";
                break;
            default:
                faceCardName = String.valueOf(value);
                break;
        }

        return faceCardName + " of " + suite + ".png";
    }

    public String getSuite() {
        return suite;
    }

    public void setSuite(String suite) {
        this.suite = suite;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getCardImageView() {
        return cardImageView;
    }

    public void setCardImageView(String cardImageView) {
        this.cardImageView = cardImageView;
    }
}
