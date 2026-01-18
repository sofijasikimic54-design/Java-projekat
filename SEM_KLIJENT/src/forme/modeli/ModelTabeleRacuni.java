/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.modeli;

import domen.Kupac;
import domen.Prodavac;
import domen.Racun;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Sofia
 */
public class ModelTabeleRacuni extends AbstractTableModel {

    List<Racun> lista;
    String[] kolone = {"Id", "Datum", "Ukupan iznos", "Prodavac", "Kupac"};

    public ModelTabeleRacuni(List<Racun> lista) {
        this.lista = lista;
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
        Racun r = lista.get(rowIndex);
        
        switch (columnIndex) {
            case 0:
                return r.getIdRacun();
            case 1:
                return r.getDatum();
            case 2:
                return r.getUkupanIznos();
            case 3:
                return r.getProdavac().getIme() + " " + r.getProdavac().getPrezime();
            case 4:
                return r.getKupac().getIme() + " " + r.getKupac().getPrezime();
            default:
                return "NA";
        }
    }

    public List<Racun> getLista() {
        return lista;
    }

    public void setLista(List<Racun> lista) {
        this.lista = lista;
    }

    public void pretrazi(Date datum, double ukupanIznos, Prodavac prodavac, Kupac kupac) {
        List<Racun> filteredList = lista.stream()
                .filter(r -> (datum == null || datum.compareTo(r.getDatum()) == 0))
                .filter(r -> (ukupanIznos == 0 || r.getUkupanIznos() == ukupanIznos))
                .filter(r -> (prodavac == null || r.getProdavac().getIdProdavac()== prodavac.getIdProdavac()))
                .filter(r -> (kupac == null || r.getKupac().getIdKupac()== kupac.getIdKupac()))
                .collect(Collectors.toList());
        this.lista = filteredList;
        fireTableDataChanged();
    }
    
}
