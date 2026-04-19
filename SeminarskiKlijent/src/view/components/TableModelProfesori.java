/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view.components;

import domain.Profesor;
import domain.Ucenik;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author LENOVO
 */
public class TableModelProfesori extends AbstractTableModel{

    List<Profesor> lista;

    public TableModelProfesori(List<Profesor> lista) {
        this.lista = lista;
    }
    
    String[] columns = {"id","ime","prezime","email","telefon"};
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
        Profesor p = lista.get(rowIndex);
        switch (columnIndex) {
            case 0: return p.getIdProfesor();
            case 1: return p.getIme();
            case 2: return p.getPrezime();
            case 3: return p.getEmail();
            case 4: return p.getTelefon();
            default: return "NA";
        }
    }

    public List<Profesor> getLista() {
        return lista;
    }
    
    
}
