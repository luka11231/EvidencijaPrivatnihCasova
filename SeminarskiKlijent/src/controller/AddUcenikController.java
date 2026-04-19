/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import coordinator.Coordinator;
import domain.Razred;
import domain.Ucenik;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import view.form.AddUcenikFrm;
import view.form.FrmMode;

/**
 *
 * @author LENOVO
 */
public class AddUcenikController {

    private final AddUcenikFrm form;
    private FrmMode mod;

    public AddUcenikController(AddUcenikFrm form) {
        this.form = form;
        addActionListeners();
    }

    private void addActionListeners() {
        form.addActionListenr(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                save(e);
            }

            private void save(ActionEvent e) {
                try {
                    String ime = form.getTxtName().getText().trim();
                    String prezime = form.getTxtLastName().getText().trim();
                    String email = form.getTxtEmail().getText().trim();

                    Razred razred = (Razred) form.getjComboBox1().getSelectedItem();

                    if (ime.isEmpty() || prezime.isEmpty() || email.isEmpty() || razred == null) {
                        JOptionPane.showMessageDialog(form, "Sistem ne može da zapamti učenika", "Greska", JOptionPane.ERROR_MESSAGE);
                        return; 
                    }
                    Ucenik ucenik = new Ucenik();
                    ucenik.setIme(ime);
                    ucenik.setPrezime(prezime);
                    ucenik.setEmail(email);
                    ucenik.setRazred(razred);

                    if (mod == FrmMode.ADD) {
                        client.communication.Communication.getInstance().addUcenik(ucenik);
                        JOptionPane.showMessageDialog(form, "Sistem je kreirao učenika.", "Kreiranje učenika", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        Ucenik existing = (Ucenik) Coordinator.getInstance().getParam("ucenik");
                        ucenik.setIdUcenika(existing.getIdUcenika());

                        client.communication.Communication.getInstance().updateUcenik(ucenik);
                        JOptionPane.showMessageDialog(form, "Sistem je zapamtio ucenika", "Izmena učenika", JOptionPane.INFORMATION_MESSAGE);
                    }

                    form.dispose();
                    // Metoda u coordinatoru koja osvezava tabelu na View formi
                    Coordinator.getInstance().refreshTableUcenik();

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(form,
                            mod == FrmMode.ADD ? "Sistem ne može da zapamti učenika." : "Sistem ne može da izmeni učenika.", "Greška", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public void openForm(FrmMode mod) {
        this.mod = mod;
        prepareForm(); // Prvo popunjavamo combo box razredima

        if (mod == FrmMode.UPDATE) {
            Ucenik ucenik = (Ucenik) Coordinator.getInstance().getParam("ucenik");
            form.getTxtName().setText(ucenik.getIme());
            form.getTxtLastName().setText(ucenik.getPrezime());
            form.getTxtEmail().setText(ucenik.getEmail());
            // Selektujemo razred u combo boxu koji učenik već ima
            form.getjComboBox1().setSelectedItem(ucenik.getRazred());

            form.setTitle("Izmena učenika");
        } else {
            form.setTitle("Dodavanje učenika");
        }
        form.setVisible(true);
    }

    private void prepareForm() {
        try {
            // Popunjavanje ComboBox-a razredima sa servera
            List<Razred> razredi = client.communication.Communication.getInstance().loadRazred();
            form.getjComboBox1().removeAllItems();
            for (Razred r : razredi) {
                form.getjComboBox1().addItem(r);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(form, "Greška pri učitavanju razreda.", "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
}
