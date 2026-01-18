/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.skiOprema;

import operacije.mesto.*;
import domen.Kupac;
import domen.Mesto;
import domen.SkiOprema;
import java.util.List;
import operacije.ApstraktnaGenerickaOperacija;

/**
 *
 * @author Sofia
 */
public class UcitajSkiOpremuSO extends ApstraktnaGenerickaOperacija{
    List<SkiOprema> skiOprema;
    
    @Override
    protected void preduslovi(Object param) throws Exception {

    }

    @Override
    protected void izvrsiOperaciju(Object param, String kljuc) throws Exception {
        skiOprema = broker.getAll(new SkiOprema(), "");
    }

    public List<SkiOprema> getSkiOprema() {
        return skiOprema;
    }

    public void setSkiOprema(List<SkiOprema> skiOprema) {
        this.skiOprema = skiOprema;
    }

}
