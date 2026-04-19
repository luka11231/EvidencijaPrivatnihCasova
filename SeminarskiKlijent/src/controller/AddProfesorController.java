/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import coordinator.Coordinator;
import domain.Profesor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import view.form.FrmAddProfesor;
import view.form.FrmMode;

/**
 *
 * @author LENOVO
 */
public class AddProfesorController {
    private final FrmAddProfesor form;
    private FrmMode mod;

    public AddProfesorController(FrmAddProfesor form) {
        this.form = form;
        addActionListeners();
    }

    private void addActionListeners() {
        form.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                add(e);
            }

            private void add(ActionEvent e) {
                String name = form.getTxtName().getText().trim();
                String lastName = form.getTxtLastName().getText().trim();
                String phoneNbr = form.getTxtPhoneNbr().getText().trim();
                String email = form.getTxtEmail().getText().trim();
                String username = form.getTxtUsername().getText().trim();
                String password = form.getTxtPass().getText().trim();
                
                Profesor profesor = new Profesor(name, lastName, email, phoneNbr, username, password);

                try {
                    if (mod == FrmMode.ADD) {
                        client.communication.Communication.getInstance().addProfesor(profesor);
                        JOptionPane.showMessageDialog(form, "Sistem je kreirao profesora.", "Kreiranje profesora", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        Profesor existing = (Profesor) coordinator.Coordinator.getInstance().getParam("profesor");
                        System.out.println("Existing ID: " + existing.getIdProfesor());
                        profesor.setIdProfesor((int) existing.getIdProfesor());
                        client.communication.Communication.getInstance().updateProfesor(profesor);
                        System.out.println("Profesor ID pre slanja: " + profesor.getIdProfesor());
                        JOptionPane.showMessageDialog(form, "Sistem je izmenio profesora.", "Izmena profesora", JOptionPane.INFORMATION_MESSAGE);
                    }
                    form.dispose();
                    Coordinator.getInstance().refreshTableProfesor();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(form, 
                        mod == FrmMode.ADD ? "Sistem ne može da zapamti profesora." : "Sistem ne može da izmeni profesora.", "Greška", JOptionPane.ERROR_MESSAGE);
                }
            }
            
            
            
            
        });
    }
    
    public void openForm(FrmMode mod) {
        this.mod = mod;
        if (mod == FrmMode.UPDATE) {
            Profesor profesor = (Profesor) Coordinator.getInstance().getParam("profesor");
            form.getTxtName().setText(profesor.getIme());
            form.getTxtLastName().setText(profesor.getPrezime());
            form.getTxtPhoneNbr().setText(profesor.getTelefon());
            form.getTxtEmail().setText(profesor.getEmail());
            form.getTxtUsername().setText(profesor.getKorisnickoIme());
            form.getTxtPass().setText(profesor.getSifra());
            form.setTitle("Izmena predavača");
        } else {
            form.setTitle("Dodavanje predavača");
        }
        form.setVisible(true);
        }

    
    


}
