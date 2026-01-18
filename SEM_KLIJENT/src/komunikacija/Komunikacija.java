/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import cordinator.Cordinator;
import domen.Kupac;
import domen.Mesto;
import domen.Prodavac;
import domen.Racun;
import domen.SkiOprema;
import domen.SpecijalizovanKurs;
import domen.StavkaRacuna;
import forme.PrikazKupacaForma;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Sofia
 */
public class Komunikacija {
    
    private Socket socket;
    private Posiljalac posiljalac;
    private Primalac primalac;
    private static Komunikacija instance;
    private PrikazKupacaForma pkf;

    public void setPkf(PrikazKupacaForma pkf) {
        this.pkf = pkf;
    }

    private Komunikacija() {
    }

    public static Komunikacija getInstance() {
        if(instance == null) instance = new Komunikacija();
        return instance;
    }
    
    public void konekcija() {
        try {
            socket = new Socket("localhost", 9000);
            posiljalac = new Posiljalac(socket);
            primalac = new Primalac(socket);
        } catch (IOException ex) {
            System.out.println("Sistem nije povezan");
        }
    }

    public Prodavac login(String usrename, String password) throws Exception {
        Prodavac p = new Prodavac();
        p.setKorisnickoIme(usrename);
        p.setLozinka(password);
        Zahtev z = new Zahtev(Operacija.LOGIN, p);
        
        posiljalac.posalji(z);
        
        Odgovor odg = (Odgovor) primalac.primi();
        p = (Prodavac) odg.getOdgovor();
        if (odg.getGreska() == null) {
            System.out.println("USPEH");
            return p;
        } else {
            System.out.println("GRESKA");
            throw odg.getGreska();
        }
    }

    public List<Kupac> ucitajKupce() {
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_KUPCE, null);
        List<Kupac> kupci = new ArrayList<>();
        
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        kupci = (List<Kupac>) odgovor.getOdgovor();
        return kupci;
    }

    public void obrisiKupca(Kupac k) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.OBRISI_KUPCA, k);
        posiljalac.posalji(zahtev);
        
        Odgovor odg = (Odgovor) primalac.primi();
        if (odg.getGreska() == null) {
            System.out.println("USPEH");
        } else {
            System.out.println("GRESKA");
            throw odg.getGreska();
        }
    }

    public List<Mesto> ucitajMesta() {
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_MESTA, null);
        List<Mesto> mesta = new ArrayList<>();
        
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        mesta = (List<Mesto>) odgovor.getOdgovor();
        return mesta;
    }

    public void dodajKupca(Kupac kupac) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.UBACI_KUPCA, kupac);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getGreska() == null) {
            System.out.println("USPEH");
        } else {
            System.out.println("GRESKA");
            throw odgovor.getGreska();
        }
    }

    public void promeniKupca(Kupac kupac) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.PROMENI_KUPCA, kupac);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getGreska() == null) {
            System.out.println("USPEH");
            Cordinator.getInstance().osveziFormu();
        } else {
            System.out.println("GRESKA");
            throw odgovor.getGreska();
        }
    }

    public List<Racun> ucitajRacune() {
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_RACUNE, null);
        List<Racun> racuni = new ArrayList<>();
        
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        racuni = (List<Racun>) odgovor.getOdgovor();
        return racuni;
    }

    public List<SkiOprema> ucitajSkiOpremu() {
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_SKI_OPREMU, null);
        List<SkiOprema> skiOprema = new ArrayList<>();
        
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        skiOprema = (List<SkiOprema>) odgovor.getOdgovor();
        System.out.println("KLASA KOmunikacija: " + skiOprema);
        return skiOprema;
    }

    public void kreirajRacun(Racun racun) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.UBACI_RACUN, racun);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getGreska() == null) {
            System.out.println("USPEH");
            Cordinator.getInstance().osveziRacunTabelu();
        } else {
            System.out.println("GRESKA");
            throw odgovor.getGreska();
        }
    }

    public void promeniRacun(Racun racun) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.PROMENI_RACUN, racun);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getGreska() == null) {
            System.out.println("USPEH");
            Cordinator.getInstance().osveziRacunTabelu();
        } else {
            System.out.println("GRESKA");
            throw odgovor.getGreska();
        }
    }

    public List<Prodavac> ucitajProdavce() {
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_PRODAVCE, null);
        List<Prodavac> prodavci = new ArrayList<>();
        
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        prodavci = (List<Prodavac>) odgovor.getOdgovor();
        return prodavci;
    }

    public void ubaciSpecijalizovanKurs(SpecijalizovanKurs sk) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.UBACI_SPECIJALIZOVAN_KURS, sk);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if (odgovor.getGreska() == null) {
            System.out.println("USPEH");
        } else {
            System.out.println("GRESKA");
            throw odgovor.getGreska();
        }
    }
    
}
