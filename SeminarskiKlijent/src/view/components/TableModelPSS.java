/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view.components;

import domain.ProfesorStrucnaSprema;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;

/**
 *
 * @author LENOVO
 */
public class TableModelPSS extends AbstractTableModel {

    private List<ProfesorStrucnaSprema> lista;
    private String[] kolone = {"Profesor", "Stručna sprema", "Datum sticanja"};

    public TableModelPSS(List<ProfesorStrucnaSprema> lista) {
        this.lista = (lista == null) ? new ArrayList<>() : lista;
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
    public String getColumnName(int col) {
        return kolone[col];
    }

    @Override
    public Object getValueAt(int row, int col) {
        ProfesorStrucnaSprema pss = lista.get(row);
        switch (col) {
            case 0:
                return pss.getProfesor().getIme() + " " + pss.getProfesor().getPrezime();
            case 1:
                return pss.getStrucnaSprema().getNaziv();
            case 2:
                LocalDate datum = pss.getDatumSticanja();
                if (datum == null) {
                    return "N/A";
                }
                DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd.MM.yyyy");
                return datum.format(dtf);
            default:
                return null;
        }
    }

}
