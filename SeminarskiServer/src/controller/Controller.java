/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import domain.EvidencijaTermina;
import domain.Predmet;
import domain.Profesor;
import domain.ProfesorStrucnaSprema;
import domain.Razred;
import domain.StavkaEvidencijeTermina;
import domain.StrucnaSprema;
import domain.Ucenik;
import java.util.List;
import so.evidencijaTermina.AddEvidencijaTerminaSO;
import so.evidencijaTermina.DeleteEvidencijaTerminaSO;
import so.evidencijaTermina.GetEvidencijaTerminaSO;
import so.evidencijaTermina.SearchEvidencijaTerminaSO;
import so.evidencijaTermina.UpdateEvidencijaTerminaSO;
import so.login.LoginSO;
import so.predmet.AddPredmetSO;
import so.predmet.DeletePredmetSO;
import so.predmet.GetPredmetSO;
import so.predmet.SearchPredmetSO;
import so.predmet.UpdatePredmetSO;
import so.profesor.AddProfesorSO;
import so.profesor.DeleteProfesorSO;
import so.profesor.LoadProfesoriSO;
import so.profesor.SearchProfesorSO;
import so.profesor.UpdateProfesorSO;
import so.profesorstrucnasprema.GetProfesorStrucnaSpremaSO;
import so.razred.AddRazredSO;
import so.razred.DeleteRazredSO;
import so.razred.GetRazredSO;
import so.razred.SearchRazredSO;
import so.razred.UpdateRazredSO;
import so.stavkaEvidencijeTermina.GetStavkaEvidencijeTerminaSO;
import so.strucnasprema.AddStrucnaSpremaSO;
import so.strucnasprema.DeleteStrucnaSpremaSO;
import so.strucnasprema.GetStrucnaSpremaSO;
import so.strucnasprema.SearchStrucnaSpremaSO;
import so.strucnasprema.UpdateStrucnaSpremaSO;
import so.ucenik.AddUcenikSO;
import so.ucenik.DeleteUcenikSO;
import so.ucenik.GetUcenikSO;
import so.ucenik.SearchUcenikSO;
import so.ucenik.UpdateUcenikSO;

/**
 *
 * @author LENOVO
 */
public class Controller {

    private static Controller instance;

    private Controller() {
    }

    public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }

    public Profesor login(Profesor p) throws Exception {
        LoginSO op = new LoginSO();
        op.execute(p);
        System.out.println("KLASA CONTROLLER: " + op.getProfesor());
        return op.getProfesor();
    }

    public List<Profesor> loadProfesori() throws Exception {
        LoadProfesoriSO operation = new LoadProfesoriSO();
        operation.execute(null);
        System.out.println("KLASA CONTROLLER: " + operation.getProfesori());
        return operation.getProfesori();
    }

    public void deleteProfesor(Profesor p) throws Exception {
        DeleteProfesorSO op = new DeleteProfesorSO();
        op.execute(p);
        System.out.println("Controller.deleteProfesor:" + p);
    }

    public void addProfesor(Profesor profesorAdd) throws Exception {
        AddProfesorSO op = new AddProfesorSO();
        op.execute(profesorAdd);
        System.out.println("controller.Controller.addProfesor() " + profesorAdd);
    }

    public void updateProfesor(Profesor profesorUpdate) throws Exception {
        UpdateProfesorSO op = new UpdateProfesorSO();
        op.execute(profesorUpdate);
        System.out.println("controller.Controller.updateProfesor()" + profesorUpdate);
    }

    public List<Profesor> searchProfesor(Profesor search) throws Exception {
        SearchProfesorSO op = new SearchProfesorSO();
        op.execute(search);
        return op.getProfesori();
    }

    public List<StrucnaSprema> getStrucneSprema() throws Exception {
        GetStrucnaSpremaSO op = new GetStrucnaSpremaSO();
        op.execute(new StrucnaSprema());
        return op.getStrucneSprema();
    }

    public void addStrucnaSprema(StrucnaSprema ss) throws Exception {
        AddStrucnaSpremaSO op = new AddStrucnaSpremaSO();
        op.execute(ss);
    }

    public void deleteStrucnaSprema(StrucnaSprema ss) throws Exception {
        DeleteStrucnaSpremaSO op = new DeleteStrucnaSpremaSO();
        op.execute(ss);
    }

    public void updateStrucnaSprema(StrucnaSprema ss) throws Exception {
        UpdateStrucnaSpremaSO op = new UpdateStrucnaSpremaSO();
        op.execute(ss);
    }

    public List<StrucnaSprema> searchStrucnaSprema(StrucnaSprema ss) throws Exception {
        SearchStrucnaSpremaSO op = new SearchStrucnaSpremaSO();
        op.execute(ss);
        return op.getStrucneSprema();
    }

    public List<Razred> getRazredi() throws Exception {
        GetRazredSO op = new GetRazredSO();
        op.execute(new Razred());
        return op.getRazredi();
    }

    public void addRazred(Razred n) throws Exception {
        AddRazredSO op = new AddRazredSO();
        op.execute(n);
    }

    public void deleteRazred(Razred n) throws Exception {
        DeleteRazredSO op = new DeleteRazredSO();
        op.execute(n);
    }

    public void updateRazred(Razred n) throws Exception {
        UpdateRazredSO op = new UpdateRazredSO();
        op.execute(n);
    }

    public List<Razred> searchRazred(Razred n) throws Exception {
        SearchRazredSO op = new SearchRazredSO();
        op.execute(n);
        return op.getRazredi();
    }

    public List<Predmet> getPredmeti() throws Exception {
        GetPredmetSO op = new GetPredmetSO();
        op.execute(new Predmet());
        return op.getPredmeti();
    }

    public void addPredmet(Predmet p) throws Exception {
        AddPredmetSO op = new AddPredmetSO();
        op.execute(p);
        System.out.println("controller.Controller.addPredmet() " + p);
    }

    public void deletePredmet(Predmet p) throws Exception {
        DeletePredmetSO op = new DeletePredmetSO();
        op.execute(p);
    }

    public void updatePredmet(Predmet p) throws Exception {
        UpdatePredmetSO op = new UpdatePredmetSO();
        op.execute(p);
        System.out.println("controller.Controller.updatePredmet() " + p);
    }

    public List<Predmet> searchPredmet(Predmet k) throws Exception {
        SearchPredmetSO op = new SearchPredmetSO();
        op.execute(k);
        return op.getPredmeti();
    }
    
    public List<Ucenik> getUcenici() throws Exception {
        GetUcenikSO op = new GetUcenikSO();
        op.execute(new Ucenik());
        return op.getUcenici();
    }

    public void addUcenik(Ucenik u) throws Exception {
        AddUcenikSO op = new AddUcenikSO();
        op.execute(u);
        System.out.println("controller.Controller.addUcenik() " + u);
    }

    public void deleteUcenik(Ucenik u) throws Exception {
        DeleteUcenikSO op = new DeleteUcenikSO();
        op.execute(u);
        System.out.println("controller.Controller.deleteUcenik() " + u);
    }

    public void updateUcenik(Ucenik u) throws Exception {
        UpdateUcenikSO op = new UpdateUcenikSO();
        op.execute(u);
        System.out.println("controller.Controller.updateUcenik() " + u);
    }

    public List<Ucenik> searchUcenik(Ucenik u) throws Exception {
        SearchUcenikSO op = new SearchUcenikSO();
        op.execute(u);
        return op.getUcenici();
    }

    public List<EvidencijaTermina> getTermini() throws Exception {
        GetEvidencijaTerminaSO op = new GetEvidencijaTerminaSO();
        op.execute(new EvidencijaTermina());
        System.out.println("controller.Controller.getTermini() " + op.getTermini());
        return op.getTermini();
    }


    public List<StavkaEvidencijeTermina> getStavke(int id) throws Exception {
        GetStavkaEvidencijeTerminaSO op = new GetStavkaEvidencijeTerminaSO();
        op.execute(id);
        System.out.println("controller.Controller.getTermini() " + op.getStavke());
        return op.getStavke();
    }

    public void obrisiEvidencijaTermina(EvidencijaTermina et) throws Exception {
        DeleteEvidencijaTerminaSO op = new DeleteEvidencijaTerminaSO();
        op.execute(et);
        System.out.println("controller.Controller.deleteUcenik() " + et);
    }

    public void addEvidencijaTermina(EvidencijaTermina et) throws Exception {
        AddEvidencijaTerminaSO op = new AddEvidencijaTerminaSO();
        op.execute(et);
    }

    public void updateET(EvidencijaTermina etUpdate) throws Exception {
        UpdateEvidencijaTerminaSO op = new UpdateEvidencijaTerminaSO();
        op.execute(etUpdate);
        System.out.println("controller.Controller.updateEvidencijaTermina() uspeh.");
    }

    public List<EvidencijaTermina> searchET(EvidencijaTermina et) throws Exception {
        SearchEvidencijaTerminaSO op = new SearchEvidencijaTerminaSO();
        op.execute(et);
        return op.getEvidencije();
    }

    public List<ProfesorStrucnaSprema> getAllProfesorStrucnaSprema() throws Exception {
    GetProfesorStrucnaSpremaSO op = new GetProfesorStrucnaSpremaSO();
    op.execute(new ProfesorStrucnaSprema());
    return op.getLista();
    }
}
