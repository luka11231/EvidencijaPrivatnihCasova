package controller;
import domain.StrucnaSprema;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import view.components.TableModelStrucnaSprema;
import view.form.ViewStrucnaSpremaFrm;

public class ViewStrucnaSpremaController {
    private final ViewStrucnaSpremaFrm form;
    
    public ViewStrucnaSpremaController(ViewStrucnaSpremaFrm form) {
        this.form = form;
        addActionListeners();
    }
    
    private void addActionListeners() {
        form.addBtnDeleteActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = form.getTblStrucnaSprema().getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(form, "Molimo izaberite stručnu spremu.", "Greška", JOptionPane.ERROR_MESSAGE);
                } else {
                    try {
                        TableModelStrucnaSprema model = (TableModelStrucnaSprema) form.getTblStrucnaSprema().getModel();
                        StrucnaSprema ss = model.getList().get(row);
                        client.communication.Communication.getInstance().deleteStrucnaSprema(ss);
                        prepareForm();
                        JOptionPane.showMessageDialog(form, "Stručna sprema je uspešno obrisana.", "Brisanje", JOptionPane.INFORMATION_MESSAGE);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(form, "Stručna sprema ne može biti obrisana.", "Greška", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        
        form.addBtnUpdateActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = form.getTblStrucnaSprema().getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(form, "Molimo izaberite stručnu spremu.", "Greška", JOptionPane.ERROR_MESSAGE);
                } else {
                    TableModelStrucnaSprema model = (TableModelStrucnaSprema) form.getTblStrucnaSprema().getModel();
                    StrucnaSprema ss = model.getList().get(row);
                    coordinator.Coordinator.getInstance().setParam("strucnaSprema", ss);
                    coordinator.Coordinator.getInstance().updateStrucnaSprema();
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
    
    public void search() {
        try {
            String naziv = form.getTxtName().getText().trim();
            List<StrucnaSprema> strSpr = client.communication.Communication.getInstance().searchStrucnaSprema(naziv);
            TableModelStrucnaSprema model = new TableModelStrucnaSprema(strSpr);
            form.getTblStrucnaSprema().setModel(model);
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
            List<StrucnaSprema> strSpr = client.communication.Communication.getInstance().loadStrucnaSprema();
            TableModelStrucnaSprema model = new TableModelStrucnaSprema(strSpr);
            form.getTblStrucnaSprema().setModel(model);
        } catch (Exception ex) {
            Logger.getLogger(ViewStrucnaSpremaController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}