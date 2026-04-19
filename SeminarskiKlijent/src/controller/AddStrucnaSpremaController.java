package controller;
import domain.StrucnaSprema;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import view.form.AddStrucnaSpremaFrm;
import view.form.FrmMode;

public class AddStrucnaSpremaController {
    private final AddStrucnaSpremaFrm form;
    private FrmMode mod;
    
    public AddStrucnaSpremaController(AddStrucnaSpremaFrm form) {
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
            
            StrucnaSprema ss = new StrucnaSprema();
            ss.setNaziv(naziv);
            ss.setOpis(opis);
            
            if (mod == FrmMode.ADD) {
                client.communication.Communication.getInstance().addStrucnaSprema(ss);
                JOptionPane.showMessageDialog(form, "Sistem je zapamtio stručnu spremu.", "Kreiranje", JOptionPane.INFORMATION_MESSAGE);
            } else {
                StrucnaSprema existing = (StrucnaSprema) coordinator.Coordinator.getInstance().getParam("strucnaSprema");
                ss.setIdStrucnaSprema(existing.getIdStrucnaSprema());
                client.communication.Communication.getInstance().updateStrucnaSprema(ss);
                JOptionPane.showMessageDialog(form, "Stručna sprema je uspešno izmenjena.", "Izmena", JOptionPane.INFORMATION_MESSAGE);
            }
            form.dispose();
            coordinator.Coordinator.getInstance().refreshTableStrucnaSprema();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(form, "Sistem ne može da zapamti stručnu spremu.", "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void setForm(FrmMode mod) {
        this.mod = mod;
        if (mod == FrmMode.UPDATE) {
            StrucnaSprema ss = (StrucnaSprema) coordinator.Coordinator.getInstance().getParam("strucnaSprema");
            form.getTxtName().setText(ss.getNaziv());
            form.getTxtArea().setText(ss.getOpis());
            form.setTitle("Izmena stručne spreme");
        } else {
            form.setTitle("Dodavanje stručne spreme");
        }
        form.setVisible(true);
    }
}