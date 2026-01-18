/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroleri;

import cordinator.Cordinator;
import domen.Kupac;
import domen.Mesto;
import domen.SkiOprema;
import forme.DetaljiKupcaForma;
import forme.FormaMod;
import forme.PrikazKupacaForma;
import forme.modeli.ModelTabeleKupac;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author Sofia
 */
public class DetaljiKupacaController {
    private final DetaljiKupcaForma dkf;
    
    public DetaljiKupacaController(DetaljiKupcaForma dkf) {
        this.dkf = dkf;
        addActionListener();
    }
    
    public void otvoriFormu() {
        pripremiFormu();
        dkf.setVisible(true);
        JOptionPane.showMessageDialog(dkf, "Sistem je nasao kupca.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void pripremiFormu() {
        ucitajComboBox();
        
        dkf.getTxtId().setEnabled(false);
        dkf.getBtnPromeni().setEnabled(false);
        dkf.getBtnObrisi().setEnabled(false);
        
        Kupac kupac = (Kupac) Cordinator.getInstance().vratiParam("kupac");
        if(kupac == null) {
            JOptionPane.showMessageDialog(dkf, "Sistem ne moze da nadje kupca.", "Greska", JOptionPane.ERROR_MESSAGE);
            return;
        }
        dkf.getTxtIme().setText(kupac.getIme());
        dkf.getTxtPrezime().setText(kupac.getPrezime());
        dkf.getTxtId().setText(kupac.getIdKupac() + "");
        dkf.getCmbMesto().setSelectedItem(kupac.getMesto());
        
        dkf.getTxtIme().setEditable(false);
        dkf.getTxtPrezime().setEditable(false);
        dkf.getCmbMesto().setEnabled(false);

    }
    
    private void addActionListener() {
        dkf.addBtnObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(dkf.getTxtId().getText());
                String ime = dkf.getTxtIme().getText();
                String prezime = dkf.getTxtPrezime().getText();
                Mesto mesto = (Mesto) dkf.getCmbMesto().getSelectedItem();
                
                Kupac kupac = new Kupac(id, ime, prezime, mesto);
                System.out.println(id);
                System.out.println(ime);
                System.out.println(prezime);
                System.out.println(mesto.getNaziv());
                try {
                    Komunikacija.getInstance().obrisiKupca(kupac);
                    Cordinator.getInstance().osveziFormu();
                    JOptionPane.showMessageDialog(dkf, "Sistem je obrisao kupca.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    pripremiFormu();
                    dkf.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(dkf, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
                    dkf.dispose();
                }
            }
        });
        dkf.addBtnPromeniActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int id = Integer.parseInt(dkf.getTxtId().getText());
                String ime = dkf.getTxtIme().getText();
                String prezime = dkf.getTxtPrezime().getText();
                Mesto mesto = (Mesto) dkf.getCmbMesto().getSelectedItem();
                
                Kupac kupac = new Kupac(id, ime, prezime, mesto);
                
                try{
                    Komunikacija.getInstance().promeniKupca(kupac);
                    Cordinator.getInstance().osveziFormu();
                    JOptionPane.showMessageDialog(null, "Sistem je zapamtio kupca.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    dkf.dispose();
                } catch(Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
                    dkf.dispose();
                }
            }
        });
        dkf.addBtnOmoguciActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dkf.getBtnObrisi().setEnabled(true);
                dkf.getBtnPromeni().setEnabled(true);
                
                Kupac kupac = (Kupac) Cordinator.getInstance().vratiParam("kupac");
                if(kupac == null) {
                    JOptionPane.showMessageDialog(dkf, "Sistem ne moze da nadje kupca.", "Greska", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                dkf.getTxtIme().setText(kupac.getIme());
                dkf.getTxtPrezime().setText(kupac.getPrezime());
                dkf.getTxtId().setText(kupac.getIdKupac() + "");
                dkf.getCmbMesto().setSelectedItem(kupac.getMesto());
                
                dkf.getTxtIme().setEditable(true);
                dkf.getTxtPrezime().setEditable(true);
                dkf.getCmbMesto().setEnabled(true);
            }
            
        });
    }

    private void ucitajComboBox() {
        List<Mesto> mesta = Komunikacija.getInstance().ucitajMesta();
        dkf.getCmbMesto().removeAllItems();
        for (Mesto m : mesta) {
            dkf.getCmbMesto().addItem(m);
        }
    }
    
}
