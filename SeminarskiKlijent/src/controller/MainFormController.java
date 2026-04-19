/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;


import coordinator.Coordinator;
import domain.Profesor;
import view.form.FrmMain;

/**
 *
 * @author LENOVO
 */
public class MainFormController {
    private final FrmMain frm;

    public MainFormController(FrmMain frm) {
        this.frm = frm;
         addActionListeners();
    }

    private void addActionListeners() {
        //todo
    }

    public void openForm() {
        Profesor ulogovani = coordinator.Coordinator.getInstance().getUlogovani();
        String imePrezime = ulogovani.getIme()+" "+ulogovani.getPrezime();
        frm.setVisible(true);
        frm.getjLabel2().setText(imePrezime);
    }
    
}
