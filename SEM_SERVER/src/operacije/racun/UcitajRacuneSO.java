/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racun;

import domen.Kupac;
import domen.Racun;
import domen.StavkaRacuna;
import java.util.ArrayList;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Sofia
 */
public class UcitajRacuneSO extends ApstraktnaGenerickaOperacija {

    List<Racun> racuni;

    @Override
    protected void preduslovi(Object param) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        String uslov = " JOIN PRODAVAC ON RACUN.IDPRODAVAC = PRODAVAC.IDPRODAVAC\n"
                + " JOIN KUPAC ON RACUN.IDKUPAC = KUPAC.IDKUPAC \n"
                + " JOIN MESTO ON KUPAC.IDMESTO = MESTO.IDMESTO ORDER BY RACUN.IDRACUN ASC";
        racuni = broker.getAll(new Racun(), uslov);
        
        for (Racun racun : racuni) {
            String stavkaUslov = " JOIN SKIOPREMA ON STAVKARACUNA.IDSKIOPREMA = SKIOPREMA.IDSKIOPREMA WHERE IDRACUN = " + racun.getIdRacun() + " ";
            List<StavkaRacuna> stavke = broker.getAll(new StavkaRacuna(), stavkaUslov);
            racun.setListaStavki((ArrayList<StavkaRacuna>) stavke);
        }
    }

    public List<Racun> getRacuni() {
        return racuni;
    }

    public void setRacuni(List<Racun> racuni) {
        this.racuni = racuni;
    }
}
