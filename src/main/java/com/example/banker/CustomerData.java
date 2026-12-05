package com.example.banker;

public class CustomerData {
    private String numberData;
    private String nameData;
    private String codeData;
    private String cardData;

    public String getNumberData() {
        return numberData;
    }

    public void setNumberData(String NumberData) {
        numberData = NumberData;
    }

    public String getNameData() {
        return nameData;
    }

    public void setNameData(String nameData) {
        this.nameData = nameData;
    }

    public String getCodeData() {
        return codeData;
    }

    public void setCodeData(String codeData) {
        this.codeData = codeData;
    }

    public String getCardData() {
        return cardData;
    }

    public void setCardData(String CardData) {
        cardData = CardData;
    }

    public CustomerData(String NumberData, String nameData, String codeData, String CardData) {
        this.numberData = NumberData;
        this.nameData = nameData;
        this.codeData = codeData;
        this.cardData = CardData;
    }
}