package controller;
import domain.Predmet;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import view.form.AddPredmetFrm;
import view.form.FrmMode;

public class AddPredmetController {
    private final AddPredmetFrm form;
    private FrmMode mod;
    
    public AddPredmetController(AddPredmetFrm form) {
        this.form = form;
        addActionListeners();
    }
    
    private void addActionListeners() {
        form.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                save();
            }
        });
    }
    
    private void save() {
        try {
            String naziv = form.getTxtName().getText().trim();
            String opis = form.getTxtArea().getText().trim();
            
            Predmet predmet = new Predmet(naziv, opis);
            
            if (mod == FrmMode.ADD) {
                client.communication.Communication.getInstance().addPredmet(predmet);
                JOptionPane.showMessageDialog(form, "Predmet je uspešno kreiran.", "Kreiranje predmeta", JOptionPane.INFORMATION_MESSAGE);
            } else {
                Predmet existing = (Predmet) coordinator.Coordinator.getInstance().getParam("predmet");
                predmet.setIdPredmet(existing.getIdPredmet());
                client.communication.Communication.getInstance().updatePredmet(predmet);
                JOptionPane.showMessageDialog(form, "Predmet je uspešno izmenjen.", "Izmena predmeta", JOptionPane.INFORMATION_MESSAGE);
            }
            form.dispose();
            coordinator.Coordinator.getInstance().refreshTablePredmet();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(form, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void setForm(FrmMode mod) {
        this.mod = mod;
        if (mod == FrmMode.UPDATE) {
            Predmet predmet = (Predmet) coordinator.Coordinator.getInstance().getParam("predmet");
            form.getTxtName().setText(predmet.getNaziv());
            form.getTxtArea().setText(predmet.getOpis());
            form.setTitle("Izmena predmeta");
        } else {
            form.setTitle("Dodavanje predmeta");
        }
        form.setVisible(true);
    }
}