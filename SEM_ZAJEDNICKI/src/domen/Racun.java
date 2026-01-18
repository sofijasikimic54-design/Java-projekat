/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.sql.ResultSetMetaData;

/**
 *
 * @author Sofia
 */
public class Racun implements ApstraktniDomenskiObjekat {
    
    private int idRacun;
    private Date datum;
    private double ukupanIznos;
    private Prodavac prodavac;
    private Kupac kupac;
    private ArrayList<StavkaRacuna> listaStavki;
    
    public Racun(int idRacun, Date datum, double ukupanIznos, Prodavac prodavac, Kupac kupac, ArrayList<StavkaRacuna> listaStavki) {
        this.idRacun = idRacun;
        this.datum = datum;
        this.ukupanIznos = ukupanIznos;
        this.prodavac = prodavac;
        this.kupac = kupac;
        this.listaStavki = listaStavki;
    }

    public Racun() {
    }

    @Override
    public String toString() {
        return "Racun{" + "idRacun=" + idRacun + ", datum=" + datum + ", ukupanIznos=" + ukupanIznos + ", prodavac=" + prodavac + ", kupac=" + kupac + ", listaStavki=" + listaStavki + '}';
    }

    public int getIdRacun() {
        return idRacun;
    }

    public void setIdRacun(int idRacun) {
        this.idRacun = idRacun;
    }

    public Date getDatum() {
        return datum;
    }

    public void setDatum(Date datum) {
        this.datum = datum;
    }

    public double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    public Prodavac getProdavac() {
        return prodavac;
    }

    public void setProdavac(Prodavac prodavac) {
        this.prodavac = prodavac;
    }

    public Kupac getKupac() {
        return kupac;
    }

    public void setKupac(Kupac kupac) {
        this.kupac = kupac;
    }

    public ArrayList<StavkaRacuna> getListaStavki() {
        return listaStavki;
    }

    public void setListaStavki(ArrayList<StavkaRacuna> listaStavki) {
        this.listaStavki = listaStavki;
    }

    @Override
    public String vratiNazivTabele() {
        return "racun";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            //int idRacun, Date datum, double ukupanIznos, Prodavac prodavac, Kupac kupac, ArrayList<StavkaRacuna> listaStavki
            Racun racun = new Racun();
            racun.setIdRacun(rs.getInt("racun.idRacun"));
            racun.setDatum(new Date(rs.getDate("racun.datum").getTime()));
            racun.setUkupanIznos(rs.getDouble("racun.ukupanIznos"));
            Prodavac p = new Prodavac();
            p.setIdProdavac(rs.getInt("prodavac.idProdavac"));
            p.setIme(rs.getString("prodavac.ime"));
            p.setPrezime(rs.getString("prodavac.prezime"));
            p.setEmail(rs.getString("prodavac.email"));
            p.setKorisnickoIme(rs.getString("prodavac.korisnickoIme"));
            p.setLozinka(rs.getString("prodavac.lozinka"));
            Kupac k = new Kupac();
            k.setIdKupac(rs.getInt("kupac.idKupac"));
            k.setIme(rs.getString("kupac.ime"));
            k.setPrezime(rs.getString("kupac.prezime"));
            Mesto m = new Mesto();
            m.setIdMesto(rs.getInt("idMesto"));
            m.setNaziv(rs.getString("naziv"));
            k.setMesto(m);
            racun.setProdavac(p);
            racun.setKupac(k);
            lista.add(racun);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "datum,ukupanIznos,idProdavac,idKupac";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        java.sql.Date dat = new java.sql.Date(datum.getTime());
        return "'" + dat + "'," + ukupanIznos + "," + prodavac.getIdProdavac() + "," + kupac.getIdKupac();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "racun.idRacun=" + idRacun;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostZaIzmenu() {
        java.sql.Date dat = new java.sql.Date(datum.getTime());
        return "datum='" + dat + "', ukupanIznos=" + ukupanIznos + ", idProdavac=" + prodavac.getIdProdavac() 
                + ", idKupac=" + kupac.getIdKupac();
    }
    
}
