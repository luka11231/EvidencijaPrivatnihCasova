package controller;
import domain.Razred;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import view.components.TableModelRazred;
import view.form.ViewRazredFrm;

public class ViewRazredController {
    private final ViewRazredFrm form;
    
    public ViewRazredController(ViewRazredFrm form) {
        this.form = form;
        addActionListeners();
    }
    
    private void addActionListeners() {
        form.addBtnDeleteActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = form.getTblRazred().getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(form, "Molimo izaberite razred.", "Greška", JOptionPane.ERROR_MESSAGE);
                } else {
                    try {
                        TableModelRazred model = (TableModelRazred) form.getTblRazred().getModel();
                        Razred razred = model.getList().get(row);
                        client.communication.Communication.getInstance().deleteRazred(razred);
                        prepareForm();
                        JOptionPane.showMessageDialog(form, "Razred je uspešno obrisan.", "Brisanje razreda", JOptionPane.INFORMATION_MESSAGE);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(form, "Razred ne može biti obrisan.", "Greška", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        form.addBtnUpdateActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = form.getTblRazred().getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(form, "Molimo izaberite razred.", "Greška", JOptionPane.ERROR_MESSAGE);
                } else {
                    TableModelRazred model = (TableModelRazred) form.getTblRazred().getModel();
                    Razred razred = model.getList().get(row);
                    coordinator.Coordinator.getInstance().setParam("razred", razred);
                    coordinator.Coordinator.getInstance().updateRazred();
                }
            }
        });
        
        form.addBtnSearchActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                search();
            }
        });
    }
    
    private void search() {
        try {
            String naziv = form.getTxtName().getText().trim();
            List<Razred> razredi = client.communication.Communication.getInstance().searchRazred(naziv);
            TableModelRazred model = new TableModelRazred(razredi);
            form.getTblRazred().setModel(model);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(form, "Greška pri pretrazi!", "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void setForm() {
        prepareForm();
        form.setVisible(true);
    }
    
    public void prepareForm() {
        try {
            List<Razred> razredi = client.communication.Communication.getInstance().loadRazred();
            TableModelRazred model = new TableModelRazred(razredi);
            form.getTblRazred().setModel(model);
        } catch (Exception ex) {
            Logger.getLogger(ViewRazredController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}