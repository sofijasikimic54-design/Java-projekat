/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.modeli;

import domen.Kupac;
import domen.Racun;
import domen.StavkaRacuna;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Sofia
 */
public class ModelTabeleStavkaRacuna extends AbstractTableModel {

    List<StavkaRacuna> lista;
    String[] kolone = {"Rb", "Cena", "Kolicina", "Iznos stavke", "Ski oprema"};
    
    public ModelTabeleStavkaRacuna() {
        lista = new ArrayList<>();
    }
    
    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        StavkaRacuna sr = lista.get(rowIndex);
        // "Rb", "Cena", "Kolicina", "Ukupan iznos", "Ski oprema"
        switch (columnIndex) {
            case 0:
                return sr.getRb();
            case 1:
                return sr.getCena();
            case 2:
                return sr.getKolicina();
            case 3:
                return sr.getIznosStavke();
            case 4:
                return sr.getSkiOprema().getNaziv();
            default:
                return "NA";
        }
    }

    public List<StavkaRacuna> getLista() {
        return lista;
    }

    public void setLista(List<StavkaRacuna> lista) {
        this.lista = lista;
    }

    public void dodajStavku(StavkaRacuna sr) {
        lista.add(sr);
        osveziRedneBrojeve();
        fireTableDataChanged();
    }

    public void obrisiStavku(int red) {
        lista.remove(red);
        System.out.println("Je l obrisa");
        osveziRedneBrojeve();
        fireTableDataChanged();
    }

    public void dodajStavke(List<StavkaRacuna> stavke) {
        for (StavkaRacuna stavkaRacuna : stavke) {
            lista.add(stavkaRacuna);
        }
        osveziRedneBrojeve();
        fireTableDataChanged();
    }
    
    private void osveziRedneBrojeve() {
        int rb = 1;
        for (StavkaRacuna sr : lista) {
            sr.setRb(rb++);
        }
    }

}
