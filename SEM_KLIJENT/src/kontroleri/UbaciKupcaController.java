/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroleri;

import cordinator.Cordinator;
import domen.Kupac;
import domen.Mesto;
import domen.Prodavac;
import forme.UbaciKupcaForma;
import forme.FormaMod;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author Sofia
 */
public class UbaciKupcaController {
    private final UbaciKupcaForma dkf;

    public UbaciKupcaController(UbaciKupcaForma dkf) {
        this.dkf = dkf;
        addActionListener();
    }

    public void otvoriFormu(FormaMod mod) {
        pripremiFormu();
        dkf.setVisible(true);
    }

    private void addActionListener() {
        dkf.dodajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    kreiraj(e);
                } catch (Exception ex) {
                    Logger.getLogger(UbaciKupcaForma.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

            private void kreiraj(ActionEvent e) {
                try{
                    String ime = dkf.getTxtIme().getText();
                    String prezime = dkf.getTxtPrezime().getText();
                    Mesto mesto = (Mesto) dkf.getCmbMesto().getSelectedItem();
                
                    Kupac kupac = new Kupac(-1, ime, prezime, mesto);
                    
                    Komunikacija.getInstance().dodajKupca(kupac);
                    JOptionPane.showMessageDialog(dkf, "Sistem je zapamtio kupca.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    dkf.dispose();
                    
                } catch(Exception ex) {
                    JOptionPane.showMessageDialog(dkf, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        
    }

    private void pripremiFormu() {
        dkf.getTxtId().setEnabled(false);
        List<Mesto> mesta = Komunikacija.getInstance().ucitajMesta();
        dkf.getCmbMesto().removeAllItems();
        for (Mesto mesto : mesta) {
            dkf.getCmbMesto().addItem(mesto);
        }
    }
}
                                               
                            
