/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroleri;

import cordinator.Cordinator;
import domen.Kupac;
import domen.Mesto;
import forme.FormaMod;
import forme.UbaciKupcaForma;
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
public class PrikazKupacaController {
    private final PrikazKupacaForma ppf;

    public PrikazKupacaController(PrikazKupacaForma ppf) {
        this.ppf = ppf;
        addActionListener();
    }

    public void otvoriFormu() {
        pripremiFormu();
        ppf.setVisible(true);
    }

    public void pripremiFormu() {
        List<Kupac> kupci = Komunikacija.getInstance().ucitajKupce();
        ModelTabeleKupac mtk = new ModelTabeleKupac(kupci);
        
        ppf.getTblKupci().setModel(mtk);
        
        List<Mesto> mesta = Komunikacija.getInstance().ucitajMesta();
        ppf.getCmbMesto().removeAllItems();
        for (Mesto mesto : mesta) {
            ppf.getCmbMesto().addItem(mesto);
        }
    }
    
    
    private void addActionListener() {
        ppf.addBtnPretraziActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ime = ppf.getTxtIme().getText().trim();
                String prezime = ppf.getTxtPrezime().getText().trim();
                Mesto mesto = (Mesto) ppf.getCmbMesto().getSelectedItem();
                
                ModelTabeleKupac mtk = (ModelTabeleKupac) ppf.getTblKupci().getModel();
                
                mtk.pretrazi(ime, prezime, mesto);
                
                if(mtk.getLista().isEmpty()){
                    JOptionPane.showMessageDialog(ppf, "Sistem ne moze da nadje kupce po zadatim kriterijumima.", "Greska", JOptionPane.ERROR_MESSAGE);
                    ppf.dispose();
                }
                else
                    JOptionPane.showMessageDialog(ppf, "Sistem je nasao kupce po zadatim kriterijumima.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        ppf.addBtnResetujActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu();
            }
        });
        ppf.addBtnDetaljiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = ppf.getTblKupci().getSelectedRow();
                if(red == -1) {
                    JOptionPane.showMessageDialog(ppf, "Sistem ne moze da nadje kupca.", "Greska", JOptionPane.ERROR_MESSAGE);
                } else {
                    ModelTabeleKupac mtk = (ModelTabeleKupac) ppf.getTblKupci().getModel(); 
                    Kupac k = mtk.getLista().get(red);
                    Cordinator.getInstance().dodajParam("kupac", k);
                    Cordinator.getInstance().otvoriDetaljiKupcaFormu();
                }
            }
        });
    }

    public void osveziFormu() {
        pripremiFormu();
    }
}
