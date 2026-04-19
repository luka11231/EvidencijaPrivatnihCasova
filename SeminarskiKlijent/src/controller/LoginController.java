/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import client.communication.Communication;
import coordinator.Coordinator;
import domain.Profesor;
import view.form.FrmLogin;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 *
 * @author LENOVO
 */
public class LoginController {
    private final FrmLogin frm;

    public LoginController(FrmLogin frm) {
        this.frm = frm;
        addActionListeners();
    }

    private void addActionListeners() {
        frm.loginAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    login(e);
                } catch (Exception ex) {
                    Logger.getLogger(LoginController.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

            private void login(ActionEvent e) throws Exception {
                String username = frm.getTxtUsername().getText().trim();
                String password = String.valueOf(frm.getTxtPassword().getPassword());
               Communication.getInstance().connect();
               Profesor ulogovani = Communication.getInstance().login(username, password);
               
               if(ulogovani==null){
                   JOptionPane.showMessageDialog(frm, "Korisnicko ime i sifra nisu ispravni", "GRESKA", JOptionPane.ERROR_MESSAGE);
               }else{
                   Coordinator.getInstance().setUlogovani(ulogovani);
                   JOptionPane.showMessageDialog(frm, "Korisnicko ime i sifra su ispravni", "Uspesno", JOptionPane.INFORMATION_MESSAGE);
                   Coordinator.getInstance().openMainForm();
                   frm.dispose();
               }
            }
        });
    }

    public void openForm() {
        frm.setVisible(true);
    }
    
}
