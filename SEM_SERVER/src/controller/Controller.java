/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domen.Kupac;
import domen.Mesto;
import domen.Prodavac;
import domen.Racun;
import domen.SkiOprema;
import domen.SpecijalizovanKurs;
import domen.StavkaRacuna;
import java.util.ArrayList;
import java.util.List;
import operacije.racun.UcitajRacuneSO;
import operacije.kupac.UbaciKupcaSO;
import operacije.kupac.ObrisiKupcaSO;
import operacije.kupac.PromeniKupcaSO;
import operacije.kupac.UcitajKupceSO;
import operacije.prodavac.PrijaviProdavacSO;
import operacije.mesto.UcitajMestaSO;
import operacije.prodavac.UcitajProdavceSO;
import operacije.racun.UbaciRacunSO;
import operacije.racun.PromeniRacunSO;
import operacije.skiOprema.UcitajSkiOpremuSO;
import operacije.specijalizovanKurs.UbaciSpecijalizovanKursSO;

/**
 *
 * @author Sofia
 */
public class Controller {
    
    private static Controller instance;
    private List<Prodavac> prijavljeniProdavci = new ArrayList<>();

    private Controller() {
    }

    public static Controller getInstance() {
        if(instance == null) {
            instance = new Controller();
        }
        return instance;
    }

    public List<Prodavac> getPrijavljeniProdavci() {
        return prijavljeniProdavci;
    }

    public void setPrijavljeniProdavci(List<Prodavac> prijavljeniProdavci) {
        this.prijavljeniProdavci = prijavljeniProdavci;
    }

    public Prodavac prijaviProdavac(Prodavac p) throws Exception {
        PrijaviProdavacSO operacija = new PrijaviProdavacSO();
        operacija.izvrsi(p, null);
        System.out.println("KLASA Controller: " + operacija.getProdavac());
        
        return operacija.getProdavac();
    }

    public List<Kupac> ucitajKupce() throws Exception {
        UcitajKupceSO operacija = new UcitajKupceSO();
        operacija.izvrsi(null, null);
        
        return operacija.getKupci();
    }

    public void obrisiKupca(Kupac k) throws Exception {
        System.out.println("Kontroler je okej");
        ObrisiKupcaSO operacija = new ObrisiKupcaSO();
        operacija.izvrsi(k, null);
    }

    public List<Mesto> ucitajMesta() throws Exception {
        UcitajMestaSO operacija = new UcitajMestaSO();
        operacija.izvrsi(null, null);
        
        return operacija.getMesta();
    }

    public void ubaciKupca(Kupac kupac) throws Exception {
        UbaciKupcaSO operacija = new UbaciKupcaSO();
        operacija.izvrsi(kupac, null);
        
    }

    public void promeniKupca(Kupac kupac1) throws Exception {
        PromeniKupcaSO operacija = new PromeniKupcaSO();
        operacija.izvrsi(kupac1, null);
    }

    public List<Racun> ucitajRacune() throws Exception {
        UcitajRacuneSO operacija = new UcitajRacuneSO();
        operacija.izvrsi(null, null);
        System.out.println("KLASA Controller: " + operacija.getRacuni());
        return operacija.getRacuni();
    }

    public List<SkiOprema> ucitajSkiOpremu() throws Exception {
        UcitajSkiOpremuSO operacija = new UcitajSkiOpremuSO();
        operacija.izvrsi(null, null);
        System.out.println("KLASA Controller: " + operacija.getSkiOprema());
        return operacija.getSkiOprema();
    }

    public void ubaciRacun(Racun racun) throws Exception {
        UbaciRacunSO operacija = new UbaciRacunSO();
        operacija.izvrsi(racun, null);
    }

    public void promeniRacun(Racun r) throws Exception {
        PromeniRacunSO operacija = new PromeniRacunSO();
        operacija.izvrsi(r, null);
    }

    public List<Prodavac> ucitajProdavce() throws Exception {
        UcitajProdavceSO operacija = new UcitajProdavceSO();
        operacija.izvrsi(null, null);
        System.out.println("KLASA Controller: " + operacija.getProdavci());
        return operacija.getProdavci();
    }

    public void ubaciSpecijalizovanKurs(SpecijalizovanKurs sk) throws Exception {
        UbaciSpecijalizovanKursSO operacija = new UbaciSpecijalizovanKursSO();
        operacija.izvrsi(sk, null);
    }
            
}
