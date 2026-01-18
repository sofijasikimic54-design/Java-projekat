/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Sofia
 */
public class Licenca implements ApstraktniDomenskiObjekat {
    
    private Prodavac prodavac;
    private SpecijalizovanKurs specijalizovanKurs;
    private Date datum;

    public Licenca(Prodavac prodavac, SpecijalizovanKurs specijalizovanKurs, Date datum) {
        this.prodavac = prodavac;
        this.specijalizovanKurs = specijalizovanKurs;
        this.datum = datum;
    }

    public Licenca() {
    }

    public Prodavac getProdavac() {
        return prodavac;
    }

    public void setProdavac(Prodavac prodavac) {
        this.prodavac = prodavac;
    }

    public SpecijalizovanKurs getSpecijalizovanKurs() {
        return specijalizovanKurs;
    }

    public void setSpecijalizovanKurs(SpecijalizovanKurs specijalizovanKurs) {
        this.specijalizovanKurs = specijalizovanKurs;
    }

    public Date getDatum() {
        return datum;
    }

    public void setDatum(Date datum) {
        this.datum = datum;
    }

    @Override
    public String vratiNazivTabele() {
        return "licenca";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "datum";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + datum + "'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "licenca.idProdavac=" + prodavac.getIdProdavac() 
                + " AND licenca.idSpecijalizovanKurs=" + specijalizovanKurs.getIdSpecijalizovaKurs();
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostZaIzmenu() {
        return "datum='" + datum + "'";
    }
    
}
