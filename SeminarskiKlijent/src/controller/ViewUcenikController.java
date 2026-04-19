/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import client.communication.Communication;
import domain.Ucenik;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import view.components.TableModelUcenik;
import view.form.ViewUcenikFrm;

/**
 *
 * @author LENOVO
 */
public class ViewUcenikController {
    private final ViewUcenikFrm frm;

    public ViewUcenikController(ViewUcenikFrm frm) {
        this.frm = frm;
        addActionListeners();
    }

    private void addActionListeners() {
        // OBRISI
        frm.addBtnDeleteActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = frm.getTblUcenik().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(frm, "Sistem ne može da obriše učenika", "Greška", JOptionPane.ERROR_MESSAGE);
                } else {
                    TableModelUcenik m = (TableModelUcenik) frm.getTblUcenik().getModel();
                    Ucenik u = m.getList().get(red);
                    try {
                        Communication.getInstance().deleteUcenik(u);
                        JOptionPane.showMessageDialog(frm, "Sistem je obrisao učenika", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                        prepareForm(); // Osvezava tabelu
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frm, "Sistem ne može da obriše učenika", "Greška", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        // UPDATE
        frm.addBtnUpdateActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = frm.getTblUcenik().getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(frm, "Sistem ne može da nađe učenika.", "Greška", JOptionPane.ERROR_MESSAGE);
                } else {
                    TableModelUcenik model = (TableModelUcenik) frm.getTblUcenik().getModel();
                    Ucenik ucenik = model.getList().get(row);
                    
                    coordinator.Coordinator.getInstance().setParam("ucenik", ucenik);
                    coordinator.Coordinator.getInstance().updateUcenik();
                    
                }
            }
        });

        // PRETRAGA
        frm.addBtnSearchActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String ime = frm.getTxtName().getText().trim();
                    String prezime = frm.getTxtLastName().getText().trim();

                    List<Ucenik> ucenici = Communication.getInstance().searchUcenik(ime, prezime);
                    
                    // setList metoda
                    TableModelUcenik model = (TableModelUcenik) frm.getTblUcenik().getModel();
                    model.setList(ucenici);
                    
                    
                    if(ucenici.isEmpty()){
                         JOptionPane.showMessageDialog(frm, "Sistem ne može da nađe učenike po zadatim kriterijumima.", "Obaveštenje", JOptionPane.INFORMATION_MESSAGE);
                    }
                } catch (Exception ex) {
                    Logger.getLogger(ViewUcenikController.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }

    public void openForm() throws Exception {
        prepareForm();
        frm.setVisible(true);
    }

    public void prepareForm() throws Exception {
        List<Ucenik> ucenici = Communication.getInstance().loadUcenici();
        TableModelUcenik model = new TableModelUcenik(ucenici);
        frm.getTblUcenik().setModel(model);
    }
}