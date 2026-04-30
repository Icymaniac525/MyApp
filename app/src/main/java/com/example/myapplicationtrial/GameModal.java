package com.example.myapplicationtrial;

public class GameModal {
    String nama;
    String gameType;
    String genre;
    int assetImageGame;
    String detailInfo;

    public String getNama() {
        return nama;
    }

    public String getGameType() {
        return gameType;
    }

    public String getGenre() {
        return genre;
    }

    public int getAssetImageGame() {
        return assetImageGame;
    }

    public GameModal(String nama, String gameType, String genre, int assetImageGame, String detailInfo) {
        this.nama = nama;
        this.gameType = gameType;
        this.genre = genre;
        this.assetImageGame = assetImageGame;
        this.detailInfo = detailInfo;
    }

    public String getDetailInfo() {
        return detailInfo;
    }



}
