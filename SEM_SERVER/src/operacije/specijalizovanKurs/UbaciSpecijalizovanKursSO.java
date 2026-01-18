/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.specijalizovanKurs;

import domen.Kupac;
import domen.Mesto;
import domen.SpecijalizovanKurs;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Sofia
 */
public class UbaciSpecijalizovanKursSO extends ApstraktnaGenerickaOperacija {
    
    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param == null || !(param instanceof SpecijalizovanKurs)) {
            throw new Exception("Sistem ne moze da zapamti specijalizovan kurs.");
        }
        SpecijalizovanKurs spec = (SpecijalizovanKurs)param;
        if(spec.getNivo() <= 0 || spec.getNivo() >= 4 || spec.getNaziv().isEmpty()) {
            throw new Exception("Sistem ne moze da zapamti specijalizovan kurs.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.add((SpecijalizovanKurs)param);
    }
    
}
