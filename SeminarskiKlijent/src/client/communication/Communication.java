package client.communication;

import communication.Operations;
import communication.Receiver;
import communication.Request;
import communication.Response;
import communication.Sender;
import domain.EvidencijaTermina;
import domain.Predmet;
import domain.Profesor;
import domain.ProfesorStrucnaSprema;
import domain.Razred;
import domain.StavkaEvidencijeTermina;
import domain.StrucnaSprema;
import domain.Ucenik;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Communication {

    private static Communication instance;
    private Socket socket;
    private Sender sender;
    private Receiver receiver;

    private Communication() {
    }

    public static Communication getInstance() {
        if (instance == null) {
            instance = new Communication();
        }
        return instance;
    }

    public void setSocket(Socket socket) {
        this.socket = socket;
    }

    public void connect() {
        try {
            socket = new Socket("localhost", 9000);
            System.out.println("Klijent se povezao...");
            sender = new Sender(socket);
            receiver = new Receiver(socket);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public Profesor login(String username, String password) throws Exception {
        Profesor p = new Profesor();
        p.setKorisnickoIme(username);
        p.setSifra(password);
        Request request = new Request(Operations.LOGIN, p);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (Profesor) response.getResponse();
    }

    public List<Profesor> loadProfesori() throws Exception {
        Request request = new Request(Operations.LOAD_PROFESOR, null);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (List<Profesor>) response.getResponse();
    }

    public void deleteProfesor(Profesor p) throws Exception {
        Request request = new Request(Operations.DELETE_PROFESOR, p);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public void addProfesor(Profesor profesor) throws Exception {
        Request request = new Request(Operations.ADD_PROFESOR, profesor);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public void updateProfesor(Profesor profesor) throws Exception {
        Request request = new Request(Operations.UPDATE_PROFESOR, profesor);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public List<Profesor> searchProfesor(String name, String lastName) throws Exception {
        Profesor p = new Profesor();
        p.setIme(name);
        p.setPrezime(lastName);
        Request request = new Request(Operations.SEARCH_PROFESOR, p);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (List<Profesor>) response.getResponse();
    }

    public List<StrucnaSprema> loadStrucnaSprema() throws Exception {
        Request request = new Request(Operations.GET_ALL_STR_SPR, null);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (List<StrucnaSprema>) response.getResponse();
    }

    public void addStrucnaSprema(StrucnaSprema ss) throws Exception {
        Request request = new Request(Operations.ADD_STR_SPR, ss);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public void deleteStrucnaSprema(StrucnaSprema ss) throws Exception {
        Request request = new Request(Operations.DELETE_STR_SPR, ss);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public void updateStrucnaSprema(StrucnaSprema ss) throws Exception {
        Request request = new Request(Operations.UPDATE_STR_SPR, ss);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public List<StrucnaSprema> searchStrucnaSprema(String naziv) throws Exception {
        StrucnaSprema ss = new StrucnaSprema();
        ss.setNaziv(naziv);
        Request request = new Request(Operations.SEARCH_STR_SPR, ss);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (List<StrucnaSprema>) response.getResponse();
    }

    public List<Razred> loadRazred() throws Exception {
        Request request = new Request(Operations.GET_ALL_RAZRED, null);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (List<Razred>) response.getResponse();
    }

    public void addRazred(Razred r) throws Exception {
        Request request = new Request(Operations.ADD_RAZRED, r);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public void deleteRazred(Razred r) throws Exception {
        Request request = new Request(Operations.DELETE_RAZRED, r);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public void updateRazred(Razred r) throws Exception {
        Request request = new Request(Operations.UPDATE_RAZRED, r);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public List<Razred> searchRazred(String naziv) throws Exception {
        Razred n = new Razred();
        n.setNaziv(naziv);
        Request request = new Request(Operations.SEARCH_RAZRED, n);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (List<Razred>) response.getResponse();
    }

    public List<Predmet> loadPredmet() throws Exception {
        Request request = new Request(Operations.GET_ALL_PREDMET, null);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (List<Predmet>) response.getResponse();
    }

    public void addPredmet(Predmet predmet) throws Exception {
        Request request = new Request(Operations.ADD_PREDMET, predmet);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public void deletePredmet(Predmet predmet) throws Exception {
        Request request = new Request(Operations.DELETE_PREDMET, predmet);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public void updatePredmet(Predmet predmet) throws Exception {
        Request request = new Request(Operations.UPDATE_PREDMET, predmet);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public List<Predmet> searchPredmet(String naziv) throws Exception {
        Predmet p = new Predmet();
        p.setNaziv(naziv);
        Request request = new Request(Operations.SEARCH_PREDMET, p);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (List<Predmet>) response.getResponse();
    }

    public List<Ucenik> loadUcenici() throws Exception {
        Request request = new Request(Operations.GET_ALL_UCENIK, null);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (List<Ucenik>) response.getResponse();
    }

    public void addUcenik(Ucenik ucenik) throws Exception {
        Request request = new Request(Operations.ADD_UCENIK, ucenik);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public void deleteUcenik(Ucenik ucenik) throws Exception {
        Request request = new Request(Operations.DELETE_UCENIK, ucenik);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public void updateUcenik(Ucenik ucenik) throws Exception {
        Request request = new Request(Operations.UPDATE_UCENIK, ucenik);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public List<Ucenik> searchUcenik(String ime, String prezime) throws Exception {
        Ucenik u = new Ucenik();
        u.setIme(ime);
        u.setPrezime(prezime);
        Request request = new Request(Operations.SEARCH_UCENIK, u);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (List<Ucenik>) response.getResponse();
    }

    public List<EvidencijaTermina> ucitajEvidencijeTermina() throws Exception {
        Request request = new Request(Operations.GET_ALL_EVIDENCIJA, null);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (List<EvidencijaTermina>) response.getResponse();
    }

    public List<StavkaEvidencijeTermina> ucitajStavke(int idEvidencijaTermina) throws Exception {
        Request request = new Request(Operations.GET_ALL_STAVKA, idEvidencijaTermina);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (List<StavkaEvidencijeTermina>) response.getResponse();
    }

    public void obrisiTermin(EvidencijaTermina t) throws Exception {
        Request request = new Request(Operations.DELETE_EVIDENCIJA, t);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public void dodajEvidencijaTermina(EvidencijaTermina et) throws Exception {
        Request request = new Request(Operations.ADD_EVIDENCIJA, et);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public void updateET(EvidencijaTermina et) throws Exception {
        Request request = new Request(Operations.UPDATE_EVIDENCIJA, et);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw new Exception(response.getException().getMessage());
        }
    }

    public List<EvidencijaTermina> searchET(Profesor p, Ucenik u) throws Exception {
        EvidencijaTermina et = new EvidencijaTermina();
        et.setProfesor(p);
        et.setUcenik(u);
        Request request = new Request(Operations.SEARCH_EVIDENCIJA, et);
        sender.send(request);
        Response response = (Response) receiver.receive();
        if (response.getException() != null) {
            throw response.getException();
        }
        return (List<EvidencijaTermina>) response.getResponse();
    }
    
    public List<ProfesorStrucnaSprema> loadSveKvalifikacije() throws Exception {
    Request request = new Request(Operations.GET_ALL_PROF_STR_SPR, null);
    sender.send(request);
    Response response = (Response) receiver.receive();
    if (response.getException() != null) {
        throw response.getException();
    }
    return (List<ProfesorStrucnaSprema>) response.getResponse();
}
}