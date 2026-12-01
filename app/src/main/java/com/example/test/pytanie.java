package com.example.test;

public class pytanie {
    private String trescpyt;
    private  String[] odp;
    private  int poprawna;
    private boolean czypop;

    public pytanie(String trescpyt, int poprawna, String odpA,String odpB,String odpC,String odpD) {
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
