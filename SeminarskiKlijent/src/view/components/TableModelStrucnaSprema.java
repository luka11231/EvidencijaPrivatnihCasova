package view.components;
import domain.StrucnaSprema;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableModelStrucnaSprema extends AbstractTableModel {
    private List<StrucnaSprema> list;
    String[] columns = {"id", "naziv", "opis"};
    
    public TableModelStrucnaSprema(List<StrucnaSprema> list) {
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
        StrucnaSprema ss = list.get(rowIndex);
        switch (columnIndex) {
            case 0: return ss.getIdStrucnaSprema();
            case 1: return ss.getNaziv();
            case 2: return ss.getOpis();
            default: return "n/a";
        }
    }

    public List<StrucnaSprema> getList() {
        return list;
    }
}