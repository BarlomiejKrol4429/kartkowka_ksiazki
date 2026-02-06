package com.example.kartkowka;

public class Ksiazka {
    private String tytul;
    private String autor;
    private double cena;
    private int kategoria;

    public Ksiazka(String tytul, String autor, double cena, int kategoria) {
        this.tytul = tytul;
        this.autor = autor;
        this.cena = cena;
        this.kategoria = kategoria;
    }

    public String getTytul() {
        return tytul;
    }

    public void setTytul(String tytul) {
        this.tytul = tytul;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public int getKategoria() {
        return kategoria;
    }

    public void setKategoria(int kategoria) {
        this.kategoria = kategoria;
    }

    @Override
    public String toString() {
        String wybrana_kat = "Dramat";
        if (kategoria == 0){
            wybrana_kat = "Dramat";
        }
        if (kategoria == 1){
            wybrana_kat = "Epika";
        }
        if (kategoria == 2){
            wybrana_kat = "Kryminał";
        }
        return "Ksiazka " +
                '"' + tytul + '"'+ ","+ "Autora/ki: " + autor + ", Warta: " + cena + ", Tematyka: " + wybrana_kat;
    }
}
