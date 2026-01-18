/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Sofia
 */
public class StavkaRacuna implements ApstraktniDomenskiObjekat {
    
    private Racun racun;
    private int rb;
    private double cena;
    private int kolicina;
    private double iznosStavke;
    private SkiOprema skiOprema;
    
    public StavkaRacuna(Racun racun, int rb, double cena, int kolicina, double iznosStavke, SkiOprema skiOprema) {
        this.racun = racun;
        this.rb = rb;
        this.cena = cena;
        this.kolicina = kolicina;
        this.iznosStavke = iznosStavke;
        this.skiOprema = skiOprema;
    }

    public StavkaRacuna() {
    }

    @Override
    public int hashCode() {
        int hash = 5;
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
        final StavkaRacuna other = (StavkaRacuna) obj;
        if (this.rb != other.rb) {
            return false;
        }
        return Objects.equals(this.racun, other.racun);
    }

    public Racun getRacun() {
        return racun;
    }

    public void setRacun(Racun racun) {
        this.racun = racun;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public double getIznosStavke() {
        return iznosStavke;
    }

    public void setIznosStavke(double iznosStavke) {
        this.iznosStavke = iznosStavke;
    }

    public SkiOprema getSkiOprema() {
        return skiOprema;
    }

    public void setSkiOprema(SkiOprema skiOprema) {
        this.skiOprema = skiOprema;
    }

    @Override
    public String vratiNazivTabele() {
        return "stavkaracuna";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        //Racun racun, int rb, double cena, int kolicina, double iznosStavke, SkiOprema skiOprema
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            StavkaRacuna sr = new StavkaRacuna();
            sr.setRb(rs.getInt("stavkaRacuna.rb"));
            sr.setCena(rs.getDouble("stavkaRacuna.cena"));
            sr.setKolicina(rs.getInt("stavkaRacuna.kolicina"));
            sr.setIznosStavke(rs.getDouble("stavkaRacuna.iznosStavke"));
            SkiOprema skiOprema = new SkiOprema();
            skiOprema.setIdSkiOprema(rs.getInt("skiOprema.idSkiOprema"));
            skiOprema.setNaziv(rs.getString("skiOprema.naziv"));
            skiOprema.setCena(rs.getDouble("skiOprema.cena"));
            skiOprema.setTipOpreme(TipOpreme.valueOf(rs.getString("skiOprema.tipOpreme")));
            skiOprema.setBrend(rs.getString("skiOprema.brend"));
            skiOprema.setVelicina(rs.getInt("skiOprema.velicina"));
            sr.setSkiOprema(skiOprema);
            lista.add(sr);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "idRacun,cena,kolicina,iznosStavke,idSkiOprema";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return racun.getIdRacun() + ", " + cena + "," + kolicina + "," + iznosStavke + "," + skiOprema.getIdSkiOprema();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "stavkaRacuna.rb=" + rb + " AND stavkaRacuna.idRacun=" + racun.getIdRacun();
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostZaIzmenu() {
        return "cena=" + cena + ", kolicina=" + kolicina + ", iznosStavke=" + iznosStavke + ", idSkiOprema=" 
                + skiOprema.getIdSkiOprema();
    }
    
}
