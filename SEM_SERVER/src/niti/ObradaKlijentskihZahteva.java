/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

import controller.Controller;
import domen.Kupac;
import domen.Mesto;
import domen.Prodavac;
import domen.Racun;
import domen.SkiOprema;
import domen.SpecijalizovanKurs;
import domen.StavkaRacuna;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import komunikacija.Odgovor;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;
import komunikacija.Operacija;

/**
 *
 * @author Sofia
 */
public class ObradaKlijentskihZahteva extends Thread {
    
    Socket s;
    Posiljalac posiljalac;
    Primalac primalac;
    boolean kraj = false;

    public ObradaKlijentskihZahteva(Socket s) {
        this.s = s;
        posiljalac = new Posiljalac(s);
        primalac = new Primalac(s);
    }

    @Override
    public void run() {
        while (!kraj) {
            Zahtev zahtev = (Zahtev) primalac.primi();
            Odgovor odgovor = new Odgovor();
            try {
            switch (zahtev.getOperacija()) {
                case LOGIN:
                    Prodavac p = (Prodavac) zahtev.getParametar();
                    p = Controller.getInstance().prijaviProdavac(p);
                    odgovor.setOdgovor(p);
                    break;
                case UCITAJ_KUPCE:
                    List<Kupac> kupci = Controller.getInstance().ucitajKupce();
                    odgovor.setOdgovor(kupci);
                    break;
                case OBRISI_KUPCA:
                    try {
                        Kupac k = (Kupac) zahtev.getParametar();
                        Controller.getInstance().obrisiKupca(k);
                        odgovor.setOdgovor(null);
                    } catch(Exception e) {
                        odgovor.setGreska(e);
                    }
                    break;
                case UCITAJ_MESTA:
                    List<Mesto> mesta = Controller.getInstance().ucitajMesta();
                    odgovor.setOdgovor(mesta);
                    break;
                case UBACI_KUPCA:
                    Kupac kupac = (Kupac) zahtev.getParametar();
                    Controller.getInstance().ubaciKupca(kupac);
                    odgovor.setOdgovor(null);
                    break;
                case PROMENI_KUPCA:
                    Kupac kupac1 = (Kupac) zahtev.getParametar();
                    Controller.getInstance().promeniKupca(kupac1);
                    odgovor.setOdgovor(null);
                    break;
                case UCITAJ_RACUNE:
                    List<Racun> racuni = Controller.getInstance().ucitajRacune();
                    System.out.println("OKZ: " + racuni);
                    odgovor.setOdgovor(racuni);
                    break;
                case UCITAJ_SKI_OPREMU:
                    List<SkiOprema> skiOprema = Controller.getInstance().ucitajSkiOpremu();
                    System.out.println("OKZ: " + skiOprema);
                    odgovor.setOdgovor(skiOprema);
                    break;
                case UBACI_RACUN:
                    Racun racun = (Racun) zahtev.getParametar();
                    Controller.getInstance().ubaciRacun(racun);
                    odgovor.setOdgovor(null);
                    break;
                case PROMENI_RACUN:
                    Racun r = (Racun) zahtev.getParametar();
                    Controller.getInstance().promeniRacun(r);
                    odgovor.setOdgovor(null);
                    break;
                case UCITAJ_PRODAVCE:
                    List<Prodavac> prodavci = Controller.getInstance().ucitajProdavce();
                    System.out.println("OKZ: " + prodavci);
                    odgovor.setOdgovor(prodavci);
                    break;
                case UBACI_SPECIJALIZOVAN_KURS:
                    SpecijalizovanKurs sk = (SpecijalizovanKurs) zahtev.getParametar();
                    Controller.getInstance().ubaciSpecijalizovanKurs(sk);
                    odgovor.setOdgovor(null);
                    break;

                default:
                    System.out.println("Greska, ta operacija ne postoji");
            }
            } catch(Exception ex) {
                ex.printStackTrace();
                odgovor.setGreska(ex);
            }
            posiljalac.posalji(odgovor);
        }
    }
    
    public void prekini() {
        kraj = true;
        try {
            s.close();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
        interrupt();
    }
    
}
