/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import domen.TipOpreme;

/**
 *
 * @author Sofia
 */
public class SkiOprema implements ApstraktniDomenskiObjekat {
    
    private int idSkiOprema;
    private String naziv;
    private double cena;
    private TipOpreme tipOpreme;
    private String brend;
    private int velicina;
    
    public SkiOprema(int idSkiOprema, String naziv, double cena, TipOpreme tipOpreme, String brend, int velicina) {
        this.idSkiOprema = idSkiOprema;
        this.naziv = naziv;
        this.cena = cena;
        this.tipOpreme = tipOpreme;
        this.brend = brend;
        this.velicina = velicina;
    }

    public SkiOprema() {
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final SkiOprema other = (SkiOprema) obj;
        if (this.velicina != other.velicina) {
            return false;
        }
        if (!Objects.equals(this.naziv, other.naziv)) {
            return false;
        }
        if (!Objects.equals(this.brend, other.brend)) {
            return false;
        }
        return this.tipOpreme == other.tipOpreme;
    }

    @Override
    public String toString() {
        return naziv;
    }

    public int getIdSkiOprema() {
        return idSkiOprema;
    }

    public void setIdSkiOprema(int idSkiOprema) {
        this.idSkiOprema = idSkiOprema;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public TipOpreme getTipOpreme() {
        return tipOpreme;
    }

    public void setTipOpreme(TipOpreme tipOpreme) {
        this.tipOpreme = tipOpreme;
    }

    public String getBrend() {
        return brend;
    }

    public void setBrend(String brend) {
        this.brend = brend;
    }

    public int getVelicina() {
        return velicina;
    }

    public void setVelicina(int velicina) {
        this.velicina = velicina;
    }

    @Override
    public String vratiNazivTabele() {
        return "skioprema";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            int idSO = rs.getInt("skiOprema.idSkiOprema");
            String naziv = rs.getString("skiOprema.naziv");
            double cena = rs.getDouble("skiOprema.cena");
            String tipOpreme = rs.getString("skiOprema.tipOpreme");
            String brend = rs.getString("skiOprema.brend");
            int velicina = rs.getInt("skiOprema.velicina");
            TipOpreme to = TipOpreme.valueOf(tipOpreme);
            
            SkiOprema so = new SkiOprema(idSO, naziv, cena, to, brend, velicina);
            lista.add(so);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "naziv,cena,tipOpreme,brend,velicina";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + naziv + "'," + cena + ",'" + tipOpreme + "','" + brend + "'," + velicina;
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "skiOprema.idSkiOprema=" + idSkiOprema;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostZaIzmenu() {
        return "naziv='" + naziv + "', cena=" + cena + ", tipOpreme='" + tipOpreme + "', brend='" + brend +
                "', velicina=" + velicina;
    }
    
}
