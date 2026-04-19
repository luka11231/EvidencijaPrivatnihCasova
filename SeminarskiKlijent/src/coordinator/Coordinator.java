/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package coordinator;

import controller.AddEvidencijaTerminaController;
import controller.AddPredmetController;
import controller.AddProfesorController;
import controller.AddRazredController;
import controller.AddStrucnaSpremaController;
import controller.AddUcenikController;
import controller.LoginController;
import controller.MainFormController;
import controller.ViewEvidencijaController;
import controller.ViewPredmetController;
import controller.ViewRazredController;
import controller.ViewProfesorController;
import controller.ViewStrucnaSpremaController;
import controller.ViewUcenikController;
import domain.EvidencijaTermina;
import domain.Profesor;
import java.util.HashMap;
import java.util.Map;
import view.form.AddEvidencijaTerminaFrm;
import view.form.AddPredmetFrm;
import view.form.AddRazredFrm;
import view.form.AddStrucnaSpremaFrm;
import view.form.AddUcenikFrm;
import view.form.FrmAddProfesor;
import view.form.FrmLogin;
import view.form.FrmMain;
import view.form.FrmMode;
import view.form.FrmViewProfesori;
import view.form.ViewEvidencijaFrm;
import view.form.ViewPredmetFrm;
import view.form.ViewRazredFrm;
import view.form.ViewStrucnaSpremaFrm;
import view.form.ViewUcenikFrm;

/**
 *
 * @author LENOVO
 */
public class Coordinator {

    private Profesor ulogovani;
    private static Coordinator instance;
    private LoginController loginController;
    private MainFormController mainFromController;
    private ViewProfesorController viewProfesorController;
    private AddProfesorController addProfesorController;
    private ViewStrucnaSpremaController viewStrucnaSpremaController;
    private AddStrucnaSpremaController addStrucnaSpremaController;
    private ViewRazredController viewRazredController;
    private AddRazredController addRazredController;
    private ViewPredmetController viewPredmetController;
    private AddPredmetController addPredmetController;
    private ViewUcenikController viewUcenikController;
    private AddUcenikController addUcenikController;
    private ViewEvidencijaController viewEvidencijaController;
    private AddEvidencijaTerminaController addEvidencijaTerminaController;
    
    private Map<String, Object> params;

    public Coordinator() {
        params = new HashMap<>();
    }

    public static Coordinator getInstance() {
        if (instance == null) {
            instance = new Coordinator();
        }
        return instance;
    }

    public void openLoginForm() {
        loginController = new LoginController(new FrmLogin());
        loginController.openForm();
    }

    public void openMainForm() {
        mainFromController = new MainFormController(new FrmMain());
        mainFromController.openForm();
    }

    public void openPrikazProfesoraForm() throws Exception {
        viewProfesorController = new ViewProfesorController(new FrmViewProfesori());
        viewProfesorController.openForm();
    }

    public Profesor getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(Profesor ulogovani) {
        this.ulogovani = ulogovani;
    }

    public void openAddProfesorForm() {
        addProfesorController = new AddProfesorController(new FrmAddProfesor());
        addProfesorController.openForm(FrmMode.ADD);
    }

    public void setParam(String s, Object o) {
        params.put(s, o);
    }

    public Object getParam(String s) {
        return params.get(s);
    }

    public void refreshTableProfesor() throws Exception {
        viewProfesorController.prepareForm();
    }

    public void updateProfesor() {
        addProfesorController = new AddProfesorController(new FrmAddProfesor());
        addProfesorController.openForm(FrmMode.UPDATE);
    }

    public void setViewStrucnaSpremaFrm() {
        viewStrucnaSpremaController = new ViewStrucnaSpremaController(new ViewStrucnaSpremaFrm());
        viewStrucnaSpremaController.setForm();
    }

    public void setAddStrucnaSpremaFrm() {
        addStrucnaSpremaController = new AddStrucnaSpremaController(new AddStrucnaSpremaFrm());
        addStrucnaSpremaController.setForm(FrmMode.ADD);
    }

    public void updateStrucnaSprema() {
        addStrucnaSpremaController = new AddStrucnaSpremaController(new AddStrucnaSpremaFrm());
        addStrucnaSpremaController.setForm(FrmMode.UPDATE);
    }

    public void refreshTableStrucnaSprema() {
        viewStrucnaSpremaController.prepareForm();
    }

    public void setViewRazredFrm() {
        viewRazredController = new ViewRazredController(new ViewRazredFrm());
        viewRazredController.setForm();
    }

    public void setAddRazredFrm() {
        addRazredController = new AddRazredController(new AddRazredFrm());
        addRazredController.setForm(FrmMode.ADD);
    }

    public void updateRazred() {
        addRazredController = new AddRazredController(new AddRazredFrm());
        addRazredController.setForm(FrmMode.UPDATE);
    }

    public void refreshTableRazred() {
        viewRazredController.prepareForm();
    }
    
    public void setViewPredmetFrm() {
        viewPredmetController = new ViewPredmetController(new ViewPredmetFrm());
        viewPredmetController.setForm();
    }

    public void setAddPredmetFrm() {
        addPredmetController = new AddPredmetController(new AddPredmetFrm());
        addPredmetController.setForm(FrmMode.ADD);
    }

    public void updatePredmet() {
        AddPredmetController addPredmetController = new AddPredmetController(new AddPredmetFrm());
        addPredmetController.setForm(FrmMode.UPDATE);
    }

    public void refreshTablePredmet() {
        viewPredmetController.prepareForm();
    }
    
    public void openPrikazUcenikaForm() throws Exception {
        viewUcenikController = new ViewUcenikController(new ViewUcenikFrm());
        viewUcenikController.openForm();
    }

    public void openAddUcenikForm() {
        addUcenikController = new AddUcenikController(new AddUcenikFrm());
        addUcenikController.openForm(FrmMode.ADD);
    }

    public void updateUcenik() {
        addUcenikController = new AddUcenikController(new AddUcenikFrm());
        addUcenikController.openForm(FrmMode.UPDATE);
    }

    public void refreshTableUcenik() throws Exception {
        if (viewUcenikController != null) {
            viewUcenikController.prepareForm();
        }
    }
    public void setViewEvidencijaFrm() throws Exception{
        viewEvidencijaController = new ViewEvidencijaController(new ViewEvidencijaFrm());
        viewEvidencijaController.setForm();
    }

    public void setAddEvidencijaTerminaFrm() {
        setAddEvidencijaTerminaFrm(FrmMode.ADD);
    }

    public void setAddEvidencijaTerminaFrm(FrmMode frmMode) {
        addEvidencijaTerminaController = new AddEvidencijaTerminaController(new AddEvidencijaTerminaFrm());
        addEvidencijaTerminaController.setForm(frmMode);
    }

    public void addParam(String evidencijaTermina, EvidencijaTermina et) {
        params.put(evidencijaTermina,et);
    }

    public void updateEvidencijaTermina() {
        addEvidencijaTerminaController = new AddEvidencijaTerminaController(new AddEvidencijaTerminaFrm());
        addEvidencijaTerminaController.setForm(FrmMode.UPDATE);
    }
    
    
}
