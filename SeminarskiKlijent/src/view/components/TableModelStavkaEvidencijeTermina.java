/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view.components;

import domain.StavkaEvidencijeTermina;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author LENOVO
 */
public class TableModelStavkaEvidencijeTermina extends AbstractTableModel {

    private List<StavkaEvidencijeTermina> lista = new ArrayList<>();
    private final String[] kolone = {"Rbr", "Predmet", "Oblast", "Ocena", "Položio"};

    public TableModelStavkaEvidencijeTermina() {
        this.lista = new ArrayList<>();
    }

    public TableModelStavkaEvidencijeTermina(List<StavkaEvidencijeTermina> lista) {
        this.lista = lista;
    }

    @Override
    public int getRowCount() {
        if (lista == null) {
            return 0;
        }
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
        StavkaEvidencijeTermina s = lista.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return s.getRbrStavke();
            case 1:
                return s.getPredmet() != null ? s.getPredmet().getNaziv() : "N/A";
            case 2:
                return s.getOblast();
            case 3:
                return s.getOcena();
            case 4:
                return s.isPolozio() ? "DA" : "NE";
            default:
                return "N/A";
        }
    }

    public void dodajStavku(StavkaEvidencijeTermina s) {

        s.setRbrStavke(lista.size() + 1);
        lista.add(s);
        fireTableDataChanged();
        //fireTableRowsInserted(lista.size() - 1, lista.size() - 1);
    }

    public void obrisiStavku(int row) {
        if (row >= 0 && row < lista.size()) {
            lista.remove(row);
            // Nakon brisanja, moramo ponovo presložiti redne brojeve (rbrStavke)
            reorganizujRedneBrojeve();
            fireTableDataChanged();
        }
    }

    private void reorganizujRedneBrojeve() {
        int rbr = 1;
        for (StavkaEvidencijeTermina s : lista) {
            s.setRbrStavke(rbr++);
        }
    }

    //POTENCIJALNO
    public List<StavkaEvidencijeTermina> getLista() {
        return lista;
    }

    public void setLista(List<StavkaEvidencijeTermina> lista) {
        this.lista = lista;
        fireTableDataChanged();
    }

    public void obrisiStavku(StavkaEvidencijeTermina st) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
