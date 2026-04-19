package view.components;

import domain.Predmet;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author LENOVO
 */
public class TableModelPredmet extends AbstractTableModel {
    private List<Predmet> list;
    String[] columns = {"id", "Predmet", "Opis"};
    
    public TableModelPredmet(List<Predmet> list) {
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
        Predmet p = list.get(rowIndex);
        switch (columnIndex) {
            case 0: return p.getIdPredmet();
            case 1: return p.getNaziv();
            case 2: return p.getOpis();
            default: return "n/a";
        }
    }

    public List<Predmet> getList() {
        return list;
    }
}
