/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroleri;

import domen.Kupac;
import domen.Mesto;
import domen.SpecijalizovanKurs;
import forme.FormaMod;
import forme.UbaciKupcaForma;
import forme.UbaciSpecijalizovanKursForma;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;

/**
 *
 * @author Sofia
 */
public class UbaciSpecKursController {
    private final UbaciSpecijalizovanKursForma usk;

    public UbaciSpecKursController(UbaciSpecijalizovanKursForma usk) {
        this.usk = usk;
        addActionListener();
    }

    

    public void otvoriFormu() {
        usk.getTxtId().setEnabled(false);
        usk.setVisible(true);
    }

    private void addActionListener() {
        usk.ubaciAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    ubaci(e);
                } catch (Exception ex) {
                    Logger.getLogger(UbaciKupcaForma.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

            private void ubaci(ActionEvent e) {
                try{
                    
                    
                    String naziv = (String) usk.getCmbNaziv().getSelectedItem();
                    int nivo = Integer.parseInt(usk.getTxtNivo().getText());
                
                    SpecijalizovanKurs sk = new SpecijalizovanKurs(-1, naziv, nivo);
                
                    if(usk.getTxtNivo().getText().isEmpty() || nivo <= 0 || nivo >= 4) {
                        JOptionPane.showMessageDialog(usk, "Sistem ne moze da zapamti specijalizova kurs.", "Greska", JOptionPane.ERROR_MESSAGE);
                        usk.dispose();
                        return;
                    }
                    usk.getTxtId().setEditable(false);
                
                
                    Komunikacija.getInstance().ubaciSpecijalizovanKurs(sk);
                    JOptionPane.showMessageDialog(usk, "Sistem je zapamtio specijalizovan kurs.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    usk.dispose();
                } catch(Exception ex) {
                    JOptionPane.showMessageDialog(usk, "Sistem ne moze da zapamti specijalizovan kurs.", "Greska", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }
}
