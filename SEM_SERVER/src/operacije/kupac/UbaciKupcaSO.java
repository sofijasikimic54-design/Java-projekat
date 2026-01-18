/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.kupac;

import domen.Kupac;
import domen.Mesto;
import java.util.List;
import javax.swing.JOptionPane;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Sofia
 */
public class UbaciKupcaSO extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param == null || !(param instanceof Kupac)) {
            throw new Exception("Sistem ne moze da zapamti kupca.");
        }
        Kupac kupac = (Kupac)param;
        if(kupac.getIme().isEmpty() || kupac.getPrezime().isEmpty()) {
            throw new Exception("Sistem ne moze da zapamti kupca.");
        }
        List<Mesto> mesta = broker.getAll(kupac.getMesto(), null);
        if (mesta == null || mesta.isEmpty()) {
            throw new Exception("Sistem ne moze da zapamti kupca.");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        broker.add((Kupac)param);
    }
    
}
