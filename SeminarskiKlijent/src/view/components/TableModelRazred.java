package view.components;
import domain.Razred;
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TableModelRazred extends AbstractTableModel {
    private List<Razred> list;
    String[] columns = {"id", "naziv"};
    
    public TableModelRazred(List<Razred> list) {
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
        Razred n = list.get(rowIndex);
        switch (columnIndex) {
            case 0: return n.getIdRazreda();
            case 1: return n.getNaziv();
            default: return "n/a";
        }
    }

    public List<Razred> getList() {
        return list;
    }
}