/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racun;

import domen.Kupac;
import domen.Prodavac;
import domen.Racun;
import domen.StavkaRacuna;
import java.util.Date;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Sofia
 */
public class PromeniRacunSO extends ApstraktnaGenerickaOperacija{
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param == null || !(param instanceof Racun)) {
            throw new Exception("Sistem ne moze da promeni racun.");
        }
        Racun racun = (Racun)param;
        if(racun.getUkupanIznos() <= 0 || racun.getDatum() == null || racun.getDatum().after(new Date())) {
            throw new Exception("Sistem ne moze da zapamti racun.");
        }
        List<Prodavac> prodavci = broker.getAll(racun.getProdavac(), null);
        if (prodavci == null && prodavci.isEmpty()) {
            throw new Exception("Sistem ne moze da zapamti racun.");
        }
        String uslov = " JOIN MESTO ON KUPAC.IDMESTO = MESTO.IDMESTO ";
        List<Kupac> kupci = broker.getAll(racun.getKupac(), uslov);
        if (kupci == null && kupci.isEmpty()) {
            throw new Exception("Sistem ne moze da zapamti racun.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Racun r = (Racun)param;
        broker.edit(r);
        String uslov = " JOIN SKIOPREMA ON STAVKARACUNA.IDSKIOPREMA = SKIOPREMA.IDSKIOPREMA WHERE IDRACUN = " + r.getIdRacun() + " ";
        List<StavkaRacuna> stareStavke =  broker.getAll(new StavkaRacuna(), uslov);
        List<StavkaRacuna> stavke = r.getListaStavki();
        
        
        for (StavkaRacuna sr : stavke) {
            if(stareStavke.contains(sr)) {
                sr.setRacun(r);
                broker.edit(sr);
            }
            if(!stareStavke.contains(sr)) {
                sr.setRacun(r);
                broker.add(sr);
            }
        }
        
        for (StavkaRacuna sr : stareStavke) {
            if(!stavke.contains(sr)) {
                sr.setRacun(r);
                broker.delete(sr);
            }
        }
    }
    
}
