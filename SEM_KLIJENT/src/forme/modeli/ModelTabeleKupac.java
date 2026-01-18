/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package forme.modeli;

import domen.Kupac;
import domen.Mesto;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Sofia
 */
public class ModelTabeleKupac extends AbstractTableModel {

    List<Kupac> lista;
    String[] kolone = {"Id", "Ime", "Prezime", "Mesto"};

    public ModelTabeleKupac(List<Kupac> lista) {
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
        Kupac k = lista.get(rowIndex);
        
        switch (columnIndex) {
            case 0:
                return k.getIdKupac();
            case 1:
                return k.getIme();
            case 2:
                return k.getPrezime();
            case 3:
                return k.getMesto().getNaziv();
            default:
                return "NA";
        }
    }

    public List<Kupac> getLista() {
        return lista;
    }

    public void pretrazi(String ime, String prezime, Mesto mesto) {
        List<Kupac> filteredList = lista.stream()
                .filter(k -> (ime == null || ime.isEmpty() || k.getIme().toLowerCase().contains(ime.toLowerCase())))
                .filter(k -> (prezime == null || prezime.isEmpty() || k.getPrezime().toLowerCase().contains(prezime.toLowerCase())))
                .filter(k -> (mesto == null || k.getMesto().getIdMesto() == mesto.getIdMesto()))
                .collect(Collectors.toList());
        this.lista = filteredList;
        fireTableDataChanged();
    }
    
    
}
