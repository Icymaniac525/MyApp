package com.example.myapplicationtrial;

public class SiswaModal {
    String nama;
    String absen;
    String alamat;
    int assetImageUser;
    String detailInfo;




    public String getDetailInfo() {
        return detailInfo;
    }

    //Buatlah construktur
    public SiswaModal(String nama, String absen, String alamat, int assetImageUser, String detailInfo) {
        this.nama = nama;
        this.absen = absen;
        this.alamat = alamat;
        this.assetImageUser = assetImageUser;
        this.detailInfo = detailInfo;
//        this.assetImageUser = assetImageUser;
    }

    public String getNama() {
        return nama;
    }

    public String getAbsen() {
        return absen;
    }

    public String getAlamat() {
        return alamat;
    }

    public int getAssetImageUser() {
        return assetImageUser;
    }
}
