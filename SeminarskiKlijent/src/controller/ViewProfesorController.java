/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import client.communication.Communication;
import coordinator.Coordinator;
import domain.Profesor;
import domain.ProfesorStrucnaSprema;
import domain.Ucenik;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import view.components.TableModelPSS;
import view.components.TableModelProfesori;
import view.form.FrmMain;
import view.form.FrmViewProfesori;

/**
 *
 * @author LENOVO
 */
public class ViewProfesorController {

    private final FrmViewProfesori frm;

    public ViewProfesorController(FrmViewProfesori frm) {
        this.frm = frm;
        addActionListeners();
    }

    private void addActionListeners() {
        frm.addBtnObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = frm.getTblProfesori().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(frm, "Sistem ne moze da obrise profesora", "Greska", JOptionPane.ERROR_MESSAGE);
                } else {
                    TableModelProfesori m = (TableModelProfesori) frm.getTblProfesori().getModel();

                    Profesor p = m.getLista().get(red);
                    try {
                        Communication.getInstance().deleteProfesor(p);
                        JOptionPane.showMessageDialog(frm, "Sistem je uspesno obrisao profesora", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                        prepareForm();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frm, "Sistem ne moze da obrise profesora", "Greska", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
        frm.addBtnUpdateActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int row = frm.getTblProfesori().getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(frm, "Sistem ne može da nađe profesora.", "Greška", JOptionPane.ERROR_MESSAGE);
                } else {
                    TableModelProfesori model = (TableModelProfesori) frm.getTblProfesori().getModel();
                    Profesor profesor = model.getLista().get(row);
                    coordinator.Coordinator.getInstance().setParam("profesor", profesor);
                    coordinator.Coordinator.getInstance().updateProfesor();
                }
            }
        });

        frm.addBtnSearchActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = frm.getTxtName().getText().trim();
                    String lastName = frm.getTxtLastName().getText().trim();

                    List<Profesor> profesori = client.communication.Communication.getInstance().searchProfesor(name, lastName);
                    TableModelProfesori model = new TableModelProfesori(profesori);
                    frm.getTblProfesori().setModel(model);
                } catch (Exception ex) {
                    Logger.getLogger(ViewProfesorController.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });

    }

    public void openForm() throws Exception {
        prepareForm();
        frm.setVisible(true);
    }

    public void prepareForm() throws Exception {
        List<Profesor> profesori = client.communication.Communication.getInstance().loadProfesori();
        TableModelProfesori model = new TableModelProfesori(profesori);
        frm.getTblProfesori().setModel(model);
        
        List<ProfesorStrucnaSprema> sveKvalifikacije = 
        Communication.getInstance().loadSveKvalifikacije();
            
        TableModelPSS modelKval = new TableModelPSS(sveKvalifikacije);
        frm.getTblSS().setModel(modelKval);
    }

}
