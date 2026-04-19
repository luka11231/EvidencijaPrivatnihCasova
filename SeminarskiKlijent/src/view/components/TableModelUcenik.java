package view.components;

import domain.Ucenik;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author LENOVO
 */
public class TableModelUcenik extends AbstractTableModel {
    private List<Ucenik> list;
    private String[] columns = {"ID", "Ime", "Prezime", "Email", "Razred"};

    public TableModelUcenik(List<Ucenik> list) {
        this.list = list;
    }

    @Override
    public int getRowCount() {
        if (list == null) return 0;
        return list.size();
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
        Ucenik u = list.get(rowIndex);
        switch (columnIndex) {
            case 0: return u.getIdUcenika();
            case 1: return u.getIme();
            case 2: return u.getPrezime();
            case 3: return u.getEmail();
            case 4: 
                if (u.getRazred() != null) {
                    return u.getRazred().getNaziv();
                }
                return "Nema razreda";
            default: return "n/a";
        }
    }

    public List<Ucenik> getList() {
        return list;
    }
    
    public void setList(List<Ucenik> list) {
        this.list = list;
        fireTableDataChanged();
    }
    
    public Ucenik getUcenikAt(int row) {
        return list.get(row);
    }
}