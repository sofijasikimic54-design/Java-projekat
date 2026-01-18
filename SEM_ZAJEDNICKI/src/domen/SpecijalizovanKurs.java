/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domen;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Sofia
 */
public class SpecijalizovanKurs implements ApstraktniDomenskiObjekat {
    
    private int idSpecijalizovaKurs;
    private String naziv;
    private int nivo;
    
    public SpecijalizovanKurs(int idSpecijalizovaKurs, String naziv, int nivo) {
        this.idSpecijalizovaKurs = idSpecijalizovaKurs;
        this.naziv = naziv;
        this.nivo = nivo;
    }

    public SpecijalizovanKurs() {
    }

    @Override
    public String toString() {
        return naziv;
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
        final SpecijalizovanKurs other = (SpecijalizovanKurs) obj;
        if (this.nivo != other.nivo) {
            return false;
        }
        return Objects.equals(this.naziv, other.naziv);
    }

    public int getIdSpecijalizovaKurs() {
        return idSpecijalizovaKurs;
    }

    public void setIdSpecijalizovaKurs(int idSpecijalizovaKurs) {
        this.idSpecijalizovaKurs = idSpecijalizovaKurs;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public int getNivo() {
        return nivo;
    }

    public void setNivo(int nivo) {
        this.nivo = nivo;
    }

    @Override
    public String vratiNazivTabele() {
        return "specijalizovankurs";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            int idSpecKurs = rs.getInt("specijalizovanKurs.idSpecijalizovanKurs");
            String naziv = rs.getString("specijalizovanKurs.naziv");
            int nivo = rs.getInt("specijalizovanKurs.nivo");
            
            SpecijalizovanKurs sp = new SpecijalizovanKurs(idSpecijalizovaKurs, naziv, nivo);
            lista.add(sp);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "naziv,nivo";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + naziv + "'," + nivo;
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "specijalizovanKurs.idSpecijalizovanKurs=" + idSpecijalizovaKurs;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostZaIzmenu() {
        return "naziv='" + naziv + "', nivo=" + nivo;
    }
    
}
