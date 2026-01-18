/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.prodavac;

import controller.Controller;
import domen.Prodavac;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Sofia
 */
public class PrijaviProdavacSO extends ApstraktnaGenerickaOperacija {

    private Prodavac prodavac;
    @Override
    protected void preduslovi(Object param) throws Exception {
        if(param == null || !(param instanceof Prodavac)) {
            throw new Exception("Korisnicko ime i sifra nisu ispravni.");
        }
        Prodavac p = (Prodavac) param;
        if(p.getKorisnickoIme() == null || p.getKorisnickoIme().isEmpty() || p.getLozinka() == null || p.getLozinka().isEmpty()) {
            throw new Exception("Korisnicko ime i sifra nisu ispravni.");
        }
        if(Controller.getInstance().getPrijavljeniProdavci().contains(p)) {
            throw new Exception("Ne moze da se otvori glavna forma i meni");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        List<Prodavac> prodavci = broker.getAll((Prodavac)param, null);
        System.out.println("KLASA LoginOperacija SO" + prodavci);
        
        if(prodavci.contains((Prodavac)param)) {
            for (Prodavac p : prodavci) {
                if(p.equals((Prodavac)param)) {
                    prodavac = p;
                    Controller.getInstance().getPrijavljeniProdavci().add(p);
                    return;
                }
            }
        } else {
            prodavac = null;
            throw new Exception("Korisnicko ime i sifra nisu ispravni.");
        }
        
    }

    public Prodavac getProdavac() {
        return prodavac;
    }

    public void setProdavac(Prodavac prodavac) {
        this.prodavac = prodavac;
    }
    
}
