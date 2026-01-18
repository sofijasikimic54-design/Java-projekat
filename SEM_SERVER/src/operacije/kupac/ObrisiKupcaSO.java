/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.kupac;

import domen.Kupac;
import domen.Racun;
import domen.StavkaRacuna;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Sofia
 */
public class ObrisiKupcaSO extends ApstraktnaGenerickaOperacija{

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param == null || !(param instanceof Kupac)) {
            throw new Exception("Sistem ne moze da obrise kupca.");
        }
        Kupac kupac = (Kupac)param;
        if(kupac.getIme().isEmpty() || kupac.getPrezime().isEmpty()) {
            throw new Exception("Sistem ne moze da obrise kupca.");
        }
        if(kupac.getIme() == null || kupac.getPrezime() == null) {
            throw new Exception("Sistem ne moze da obrise kupca.");
        }
        String uslov = " JOIN PRODAVAC ON RACUN.IDPRODAVAC = PRODAVAC.IDPRODAVAC\n"
                + " JOIN KUPAC ON RACUN.IDKUPAC = KUPAC.IDKUPAC \n"
                + " JOIN MESTO ON KUPAC.IDMESTO = MESTO.IDMESTO WHERE KUPAC.IDKUPAC = " + kupac.getIdKupac();
        List<Racun> racuni = broker.getAll(new Racun(), uslov);
        if(racuni != null && !racuni.isEmpty()) {
            throw new Exception("Sistem ne moze da obrise kupca.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        Kupac k = (Kupac) param;
        
        broker.delete(k);
    }
    
}
