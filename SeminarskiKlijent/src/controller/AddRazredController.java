package controller;
import domain.Razred;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import view.form.AddRazredFrm;
import view.form.FrmMode;

public class AddRazredController {
    private final AddRazredFrm form;
    private FrmMode mod;
    
    public AddRazredController(AddRazredFrm form) {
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
            Razred razred = new Razred();
            razred.setNaziv(naziv);
            
            if (mod == FrmMode.ADD) {
                client.communication.Communication.getInstance().addRazred(razred);
                JOptionPane.showMessageDialog(form, "Razred je uspešno kreiran.", "Kreiranje razreda", JOptionPane.INFORMATION_MESSAGE);
            } else {
                Razred existing = (Razred) coordinator.Coordinator.getInstance().getParam("razred");
                razred.setIdRazreda(existing.getIdRazreda());
                client.communication.Communication.getInstance().updateRazred(razred);
                JOptionPane.showMessageDialog(form, "Razred je uspešno izmenjen.", "Izmena razreda", JOptionPane.INFORMATION_MESSAGE);
            }
            form.dispose();
            coordinator.Coordinator.getInstance().refreshTableRazred();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(form, ex.getMessage(), "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void setForm(FrmMode mod) {
        this.mod = mod;
        if (mod == FrmMode.UPDATE) {
            Razred razred = (Razred) coordinator.Coordinator.getInstance().getParam("razred");
            form.getTxtName().setText(razred.getNaziv());
            form.setTitle("Izmena razreda");
        } else {
            form.setTitle("Dodavanje razreda");
        }
        form.setVisible(true);
    }
}