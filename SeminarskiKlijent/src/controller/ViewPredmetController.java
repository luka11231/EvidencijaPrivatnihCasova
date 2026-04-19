package controller;
import domain.Predmet;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import view.components.TableModelPredmet;
import view.form.ViewPredmetFrm;

public class ViewPredmetController {
    private final ViewPredmetFrm form;
    
    public ViewPredmetController(ViewPredmetFrm form) {
        this.form = form;
        addActionListeners();
    }
    
    private void addActionListeners() {
        form.addBtnDeleteActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = form.getTblPredmet().getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(form, "Molimo izaberite predmet.", "Greška", JOptionPane.ERROR_MESSAGE);
                } else {
                    try {
                        TableModelPredmet model = (TableModelPredmet) form.getTblPredmet().getModel();
                        Predmet predmet = model.getList().get(row);
                        client.communication.Communication.getInstance().deletePredmet(predmet);
                        prepareForm();
                        JOptionPane.showMessageDialog(form, "Predmet je uspešno obrisan.", "Brisanje predmeta", JOptionPane.INFORMATION_MESSAGE);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(form, "Predmet ne može biti obrisan.", "Greška", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        form.addBtnUpdateActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = form.getTblPredmet().getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(form, "Molimo izaberite predmet.", "Greška", JOptionPane.ERROR_MESSAGE);
                } else {
                    TableModelPredmet model = (TableModelPredmet) form.getTblPredmet().getModel();
                    Predmet predmet = model.getList().get(row);
                    coordinator.Coordinator.getInstance().setParam("predmet", predmet);
                    coordinator.Coordinator.getInstance().updatePredmet();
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
            String naziv = form.getTxtName().getText();
            List<Predmet> predmeti = client.communication.Communication.getInstance().searchPredmet(naziv);
            TableModelPredmet model = new TableModelPredmet(predmeti);
            form.getTblPredmet().setModel(model);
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
            List<Predmet> predmetevi = client.communication.Communication.getInstance().loadPredmet();
            TableModelPredmet model = new TableModelPredmet(predmetevi);
            form.getTblPredmet().setModel(model);
        } catch (Exception ex) {
            Logger.getLogger(ViewPredmetController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}