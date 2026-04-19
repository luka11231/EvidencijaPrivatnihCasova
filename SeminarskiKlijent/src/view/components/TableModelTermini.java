/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view.components;

import domain.EvidencijaTermina;
import domain.Profesor;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author LENOVO
 */
public class TableModelTermini extends AbstractTableModel{

    List<EvidencijaTermina> lista = new ArrayList<>();;

    public TableModelTermini(List<EvidencijaTermina> lista) {
        this.lista = lista;
    }
    
    String[] columns = {"id","profesor","ucenik","prosecna ocena","datum"};
    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public String getColumnName(int column) {
        return columns[column];
    }
    

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        EvidencijaTermina e = lista.get(rowIndex);
        switch (columnIndex) {
            case 0: return e.getIdEvidencijaTermina();
            case 1: return e.getProfesor().getIme()+ " " + e.getProfesor().getPrezime();
            case 2: return e.getUcenik().getIme()+ " " + e.getUcenik().getPrezime();
            case 3: return e.getProsecnaOcena();
            case 4: return e.getDatum();
            default: return "NA";
        }
    }

    public List<EvidencijaTermina> getLista() {
        return lista;
    }
    
    
}

    

