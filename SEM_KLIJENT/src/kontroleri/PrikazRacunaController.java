/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroleri;

import cordinator.Cordinator;
import domen.Kupac;
import domen.Mesto;
import domen.Prodavac;
import domen.Racun;
import domen.StavkaRacuna;
import forme.FormaMod;
import forme.PrikazKupacaForma;
import forme.PrikazRacunaForma;
import forme.modeli.ModelTabeleKupac;
import forme.modeli.ModelTabeleRacuni;
import forme.modeli.ModelTabeleStavkaRacuna;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author Sofia
 */
public class PrikazRacunaController {
    private final PrikazRacunaForma prf;

    public PrikazRacunaController(PrikazRacunaForma prf) {
        this.prf = prf;
        addActionListener();
        addMouseListener();
    }

    public void otvoriFormu() {
        pripremiFormu();
        prf.setVisible(true);
    }

    public void pripremiFormu() {
        List<Racun> racuni = Komunikacija.getInstance().ucitajRacune();
        ModelTabeleRacuni mtr = new ModelTabeleRacuni(racuni);
        System.out.println("KLASA prController: " + racuni);
        prf.getTblRacuni().setModel(mtr);
        
        for (Racun racun : racuni) {
            List<StavkaRacuna> stavke = racun.getListaStavki();
            ModelTabeleStavkaRacuna mtsr = new ModelTabeleStavkaRacuna();
            mtsr.dodajStavke(stavke);
            System.out.println("KLASA prController: " + stavke);
            prf.getTblStavkeRacuna().setModel(mtsr);
        }
        
        List<Kupac> kupci = Komunikacija.getInstance().ucitajKupce();
        prf.getCmbKupac().removeAllItems();
        for (Kupac kupac : kupci) {
            prf.getCmbKupac().addItem(kupac);
        }
        
        List<Prodavac> prodavci = Komunikacija.getInstance().ucitajProdavce();
        prf.getCmbProdavac().removeAllItems();
        for (Prodavac p : prodavci) {
            prf.getCmbProdavac().addItem(p);
        }
    }

    private void addActionListener() {
        prf.addBtnPretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String datumString = prf.getTxtDatum().getText();
                    Date datum = null;
                    if (!datumString.isEmpty()) {
                        datum = new SimpleDateFormat("dd.MM.yyyy").parse(datumString);
                    }
                    double ukupanIznos = 0;
                    if(!prf.getTxtUkupanIznos().getText().isEmpty()) {
                        ukupanIznos = Double.parseDouble(prf.getTxtUkupanIznos().getText());
                    }
                    Prodavac prodavac = (Prodavac) prf.getCmbProdavac().getSelectedItem();
                    Kupac kupac = (Kupac) prf.getCmbKupac().getSelectedItem();
                    
                    ModelTabeleRacuni mtr = (ModelTabeleRacuni) prf.getTblRacuni().getModel();
                    
                    mtr.pretrazi(datum, ukupanIznos, prodavac, kupac);
                    
                    if(mtr.getLista().isEmpty()) 
                        JOptionPane.showMessageDialog(prf, "Sistem ne moze da nadje racune po zadatim kriterijumima.", "Greska", JOptionPane.ERROR_MESSAGE);
                    else
                        JOptionPane.showMessageDialog(prf, "Sistem je nasao racune po zadatim kriterijumima.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(prf, "Sistem ne moze da nadje racune po zadatim kriterijumima.", "Greska", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        prf.addBtnResetujActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu();
            }
        });
        prf.addBtnDetaljiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = prf.getTblRacuni().getSelectedRow();
                if(red == -1) {
                    JOptionPane.showMessageDialog(prf, "Sistem ne moze da nadje racun.", "Greska", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleRacuni mtr = (ModelTabeleRacuni) prf.getTblRacuni().getModel();
                    Racun racun = mtr.getLista().get(red);
                    
                    List<StavkaRacuna> stavke = racun.getListaStavki();
                    racun.setListaStavki((ArrayList<StavkaRacuna>) stavke);
                    Cordinator.getInstance().dodajParam("racun_za_izmenu", racun);
                    Cordinator.getInstance().otvoriGlavnuFormu(FormaMod.IZMENI);
                }
            }
        });
    }

    public void osveziFormu() {
        pripremiFormu();
    }

    private void addMouseListener() {
        prf.getTblRacuni().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int red = prf.getTblRacuni().getSelectedRow();
                if(red != -1) {
                    ModelTabeleRacuni mtr = (ModelTabeleRacuni) prf.getTblRacuni().getModel();
                    Racun racun = mtr.getLista().get(red);
                    List<StavkaRacuna> stavke = racun.getListaStavki();
                    for (StavkaRacuna stavkaRacuna : stavke) {
                        stavkaRacuna.setRacun(racun);
                    }
                    ModelTabeleStavkaRacuna mts = new ModelTabeleStavkaRacuna();
                    mts.setLista(stavke);
                    prf.getTblStavkeRacuna().setModel(mts);
                }
            }
            
        });
    }
}
