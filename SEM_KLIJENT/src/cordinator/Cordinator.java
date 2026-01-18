/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cordinator;

import domen.Prodavac;
import domen.StavkaRacuna;
import forme.DetaljiKupcaForma;
import forme.UbaciKupcaForma;
import forme.FormaMod;
import forme.GlavnaForma;
import forme.LoginForma;
import forme.PrikazKupacaForma;
import forme.PrikazRacunaForma;
import forme.UbaciSpecijalizovanKursForma;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kontroleri.DetaljiKupacaController;
import kontroleri.UbaciKupcaController;
import kontroleri.GlavnaFormaController;
import kontroleri.LoginController;
import kontroleri.PrikazKupacaController;
import kontroleri.PrikazRacunaController;
import kontroleri.UbaciSpecKursController;

/**
 *
 * @author Sofia
 */
public class Cordinator {
    
    private static Cordinator instance;
    private LoginController loginController;
    private GlavnaFormaController glavnaFormaController;
    private PrikazKupacaController pkController;
    private UbaciKupcaController dkController;
    private PrikazRacunaController prController;
    private UbaciSpecKursController uskController;
    private DetaljiKupacaController dkpController;
    private Prodavac ulogovani;
    private Map<String, Object> parametri;
    
    public Prodavac getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(Prodavac ulogovani) {
        this.ulogovani = ulogovani;
    }
    
    private Cordinator() {
        parametri = new HashMap<>();
    }
    
    public static Cordinator getInstance() {
        if(instance == null) instance = new Cordinator();
        return instance;
    }
    
    public void otvoriLoginFormu() {
        loginController = new LoginController(new LoginForma());
        loginController.otvoriFormu();
    }

    public void otvoriGlavnuFormu() {
        glavnaFormaController = new GlavnaFormaController(new GlavnaForma());
        glavnaFormaController.otvoriFormu();
    }

    public void otvoriPrikazKupacaFormu() {
        pkController = new PrikazKupacaController(new PrikazKupacaForma());
        pkController.otvoriFormu();
    }

    public void otvoriDodajKupcaForma() {
        dkController = new UbaciKupcaController(new UbaciKupcaForma());
        dkController.otvoriFormu(FormaMod.DODAJ);
    }
    
    public void dodajParam(String s, Object o) {
        parametri.put(s, o);
    }
    
    public Object vratiParam(String s) {
        return parametri.get(s);
    } 

    public void otvoriDetaljiKupcaFormu() {
        dkpController = new DetaljiKupacaController(new DetaljiKupcaForma());
        dkpController.otvoriFormu();
    }

    public void osveziFormu() {
        pkController.osveziFormu();
    }
    
    public void otvoriPrikazRacunaFormu() {
        prController = new PrikazRacunaController(new PrikazRacunaForma());
        prController.otvoriFormu();
    }

    public void otvoriGlavnuFormu(FormaMod formaMod) {
        glavnaFormaController = new GlavnaFormaController(new GlavnaForma());
        glavnaFormaController.otvoriFormu(formaMod);
    }

    public void osveziRacunTabelu() {
        prController = new PrikazRacunaController(new PrikazRacunaForma());
        prController.pripremiFormu();
    }

    public void otvoriUbaciSpecKursFormu() {
        uskController = new UbaciSpecKursController(new UbaciSpecijalizovanKursForma());
        uskController.otvoriFormu();
    }
    
}
