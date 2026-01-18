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
import domen.SkiOprema;
import domen.StavkaRacuna;
import forme.FormaMod;
import forme.GlavnaForma;
import forme.modeli.ModelTabeleStavkaRacuna;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
public class GlavnaFormaController {
    
    private final GlavnaForma gf;

    public GlavnaFormaController(GlavnaForma gf) {
        this.gf = gf;
        addActionListeners();
    }

    private void addActionListeners() {
        gf.dodajStavkuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodaj(e);
            }

            private void dodaj(ActionEvent e) {
                int kolicina = Integer.parseInt(gf.getTxtKolicina().getText());
                SkiOprema so = (SkiOprema) gf.getCmbSkiOprema().getSelectedItem();
                double ukupanIznos = kolicina * so.getCena();
                
                StavkaRacuna sr = new StavkaRacuna();
                sr.setCena(so.getCena());
                sr.setKolicina(kolicina);
                sr.setIznosStavke(ukupanIznos);
                sr.setSkiOprema(so);
                
                ModelTabeleStavkaRacuna mts = (ModelTabeleStavkaRacuna) gf.getTblStavke().getModel();
                mts.dodajStavku(sr);
            }
        });
        gf.obrisiStavkuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                obrisi(e);
            }

            private void obrisi(ActionEvent e) {
                int row = gf.getTblStavke().getSelectedRow();
                if(row != -1) {
                    ModelTabeleStavkaRacuna mts = (ModelTabeleStavkaRacuna) gf.getTblStavke().getModel();
                    mts.obrisiStavku(row);
                }
            }
        });
        gf.ubaciRacunAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    ubaci(e);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(gf, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
                }
            }

            private void ubaci(ActionEvent e) {
                try {
                    Racun racun = new Racun();
                    String datumString = gf.getTxtDatum().getText();
                    SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
                    if (datumString.trim().isEmpty()) {
                        racun.setDatum(null);
                    } else {
                        Date datum = sdf.parse(datumString);
                        racun.setDatum(datum);
                    }
                    racun.setProdavac(Cordinator.getInstance().getUlogovani());
                    racun.setKupac((Kupac) gf.getCmbKupac().getSelectedItem());
                    ModelTabeleStavkaRacuna mts = (ModelTabeleStavkaRacuna) gf.getTblStavke().getModel();
                    List<StavkaRacuna> stavke = mts.getLista();
                    double ukupanIznos = 0;
                    for (StavkaRacuna stavkaRacuna : stavke) {
                        ukupanIznos += stavkaRacuna.getIznosStavke();
                    }
                    racun.setUkupanIznos(ukupanIznos);
                    for (StavkaRacuna stavkaRacuna : stavke) {
                        stavkaRacuna.setRacun(racun);
                    }
                    racun.setListaStavki((ArrayList<StavkaRacuna>) stavke);
                    gf.getTxtId().setEditable(false);
                    
                    Komunikacija.getInstance().kreirajRacun(racun);
                    JOptionPane.showMessageDialog(null, "Sistem je zapamtio racun.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                }catch(ParseException ex) {
                    JOptionPane.showMessageDialog(null, "Sistem ne moze da zapamti racun.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(gf, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        gf.promeniRacunAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    promeni(e);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(gf, ex.getMessage(), "Greska", JOptionPane.ERROR_MESSAGE);
                }
            }

            private void promeni(ActionEvent e) {
                try {
                    Racun racun = new Racun();
                    String datumString = gf.getTxtDatum().getText();
                    SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
                    if (datumString.trim().isEmpty()) {
                        racun.setDatum(null);
                    } else {
                        Date datum = sdf.parse(datumString);
                        racun.setDatum(datum);
                    }
                    racun.setProdavac(Cordinator.getInstance().getUlogovani());
                    racun.setKupac((Kupac) gf.getCmbKupac().getSelectedItem());
                    ModelTabeleStavkaRacuna mts = (ModelTabeleStavkaRacuna) gf.getTblStavke().getModel();
                    List<StavkaRacuna> stavke = mts.getLista();
                    racun.setIdRacun(Integer.parseInt(gf.getTxtId().getText()));
                    double ukupanIznos = 0;
                    for (StavkaRacuna stavkaRacuna : stavke) {
                        ukupanIznos += stavkaRacuna.getIznosStavke();
                    }
                    racun.setUkupanIznos(ukupanIznos);
                    for (StavkaRacuna stavkaRacuna : stavke) {
                        stavkaRacuna.setRacun(racun);
                    }
                    racun.setListaStavki((ArrayList<StavkaRacuna>) stavke);
                    
                    Komunikacija.getInstance().promeniRacun(racun);
                    JOptionPane.showMessageDialog(null, "Sistem je zapamtio racun.", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    gf.dispose();
                }catch(ParseException ex) {
                    JOptionPane.showMessageDialog(null, "Sistem ne moze da zapamti racun.", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    gf.dispose();
                } catch (Exception exc) {
                    JOptionPane.showMessageDialog(gf, exc.getMessage(), "GRESKA", JOptionPane.ERROR_MESSAGE);
                    gf.dispose();
                }
            }
        });
        gf.omoguciIzmenuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    omoguciIzmenu(e);
                } catch (Exception ex) {
                    Logger.getLogger(GlavnaFormaController.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

            private void omoguciIzmenu(ActionEvent e) throws ParseException {
                gf.getBtnPromeni().setEnabled(true);
                gf.getBtnDodajStavku().setEnabled(true);
                gf.getBtnObrisiStavku().setEnabled(true);
                
                gf.getCmbKupac().setEnabled(true);
                gf.getTxtDatum().setEditable(true);
                gf.getTxtKolicina().setEnabled(true);
                gf.getCmbSkiOprema().setEnabled(true);
            }
        });
    }

    public void otvoriFormu() {
        gf.getTxtId().setEnabled(false);
        
        gf.getBtnOmoguciIzmenu().setVisible(false);
        gf.getBtnPromeni().setVisible(false);
        
        Prodavac ulogovani = Cordinator.getInstance().getUlogovani();
        gf.setVisible(true);
        gf.getLblUlogovani().setText(ulogovani.toString());
        
        List<StavkaRacuna> praznaLista = new ArrayList<>();
        ModelTabeleStavkaRacuna mts = new ModelTabeleStavkaRacuna();
        gf.getTblStavke().setModel(mts);
        
        popuniComboBoxeve();
    }

    private void popuniComboBoxeve() {
        List<Kupac> kupci = Komunikacija.getInstance().ucitajKupce();
        gf.getCmbKupac().removeAllItems();
        for (Kupac kupac : kupci) {
            gf.getCmbKupac().addItem(kupac);
        }
        
        List<SkiOprema> skiOprema = Komunikacija.getInstance().ucitajSkiOpremu();
        gf.getCmbSkiOprema().removeAllItems();
        for (SkiOprema skiOprema1 : skiOprema) {
            gf.getCmbSkiOprema().addItem(skiOprema1);
        }
    }

    public void otvoriFormu(FormaMod formaMod) {
        gf.getTxtId().setEnabled(false);
        
        Prodavac ulogovani = Cordinator.getInstance().getUlogovani();
        gf.setVisible(true);
        gf.getLblUlogovani().setText(ulogovani.toString());
        
        List<StavkaRacuna> praznaLista = new ArrayList<>();
        ModelTabeleStavkaRacuna mts = new ModelTabeleStavkaRacuna();
        gf.getTblStavke().setModel(mts);
        
        popuniComboBoxeve();
        
        if(formaMod == FormaMod.IZMENI) {
            gf.setTitle("Detalji racuna");
            
            gf.getBtnKreiraj().setVisible(false);
            
            gf.getjMenuBar1().setVisible(false);
            gf.getLblUlogovani().setVisible(false);
            gf.getjLabel1().setVisible(false);
            
            gf.getBtnPromeni().setEnabled(false);
            gf.getBtnDodajStavku().setEnabled(false);
            gf.getBtnObrisiStavku().setEnabled(false);
            Racun r = (Racun) Cordinator.getInstance().vratiParam("racun_za_izmenu");
            if(r == null) {
                JOptionPane.showMessageDialog(gf, "Sistem ne moze da nadje racun.", "Greska", JOptionPane.ERROR_MESSAGE);
                return;
            }
            mts.setLista(r.getListaStavki());
            gf.getTxtId().setEnabled(false);
            gf.getTxtId().setText(r.getIdRacun() + "");
            gf.getCmbKupac().setSelectedItem(r.getKupac());
            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
            String datString = sdf.format(r.getDatum());
            gf.getTxtDatum().setText(datString);
            
            gf.getCmbKupac().setEnabled(false);
            gf.getTxtDatum().setEditable(false);
            gf.getTxtKolicina().setEnabled(false);
            gf.getCmbSkiOprema().setEnabled(false);
            
            JOptionPane.showMessageDialog(gf, "Sistem je nasao racun.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
        }
            
    }
    
}
