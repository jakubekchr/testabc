package com.example.test;

public class pytanie {
    private String trescpyt;
    private  String[] odp;
    private  int poprawna;

    public String getTrescpyt() {
        return trescpyt;
    }

    public String[] getOdp() {
        return odp;
    }

    public int getPoprawna() {
        return poprawna;
    }

    public boolean isCzypop() {
        return czypop;
    }

    private boolean czypop;

    public void setCzypop(boolean czypop) {
        this.czypop = czypop;
    }

    public pytanie(String trescpyt, int poprawna, String odpA, String odpB, String odpC, String odpD) {
        this.trescpyt = trescpyt;
        this.poprawna = poprawna;
        odp = new String[]{
                odpA,
                odpB,
                odpC,
                odpD,
        };
    }
}
