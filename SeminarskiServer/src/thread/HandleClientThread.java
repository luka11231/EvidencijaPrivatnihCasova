/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thread;

import communication.Operations;
import communication.Receiver;
import communication.Request;
import communication.Response;
import communication.Sender;
import controller.Controller;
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
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author LENOVO
 */
public class HandleClientThread extends Thread {

    Socket socket;
    Sender sender;
    Receiver receiver;
    boolean stopped = false;

    public HandleClientThread(Socket socket) {
        this.socket = socket;
        sender = new Sender(socket);
        receiver = new Receiver(socket);
    }

    @Override
    public void run() {
        while (!stopped) {
            try {
                Request request = (Request) receiver.receive();
                Response response = new Response();
                switch (request.getOperation()) {
                    case LOGIN:
                        try {
                            Profesor p = (Profesor) request.getArgument();
                            p = Controller.getInstance().login(p);
                            response.setResponse(p);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case LOAD_PROFESOR:
                        try {
                            List<Profesor> profesori = Controller.getInstance().loadProfesori();
                            response.setResponse(profesori);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case DELETE_PROFESOR:
                        try {
                            Profesor prof = (Profesor) request.getArgument();
                            Controller.getInstance().deleteProfesor(prof);
                            response.setResponse(null);
                        } catch (Exception e) {
                            response.setException(e);
                        }
                        break;
                    case ADD_PROFESOR:
                        try {
                            Profesor profesorAdd = (Profesor) request.getArgument();
                            Controller.getInstance().addProfesor(profesorAdd);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case UPDATE_PROFESOR:
                        try {
                            Profesor profesorUpdate = (Profesor) request.getArgument();
                            Controller.getInstance().updateProfesor(profesorUpdate);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case SEARCH_PROFESOR:
                        try {
                            Profesor search = (Profesor) request.getArgument();
                            List<Profesor> result = Controller.getInstance().searchProfesor(search);
                            response.setResponse(result);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case GET_ALL_STR_SPR:
                        try {
                            List<StrucnaSprema> strSpr = Controller.getInstance().getStrucneSprema();
                            response.setResponse(strSpr);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case ADD_STR_SPR:
                        try {
                            StrucnaSprema ssAdd = (StrucnaSprema) request.getArgument();
                            Controller.getInstance().addStrucnaSprema(ssAdd);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case DELETE_STR_SPR:
                        try {
                            StrucnaSprema ssDel = (StrucnaSprema) request.getArgument();
                            Controller.getInstance().deleteStrucnaSprema(ssDel);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case UPDATE_STR_SPR:
                        try {
                            StrucnaSprema ssUpdate = (StrucnaSprema) request.getArgument();
                            Controller.getInstance().updateStrucnaSprema(ssUpdate);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case SEARCH_STR_SPR:
                        try {
                            StrucnaSprema ssSearch = (StrucnaSprema) request.getArgument();
                            List<StrucnaSprema> ssResponse = Controller.getInstance().searchStrucnaSprema(ssSearch);
                            response.setResponse(ssResponse);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case GET_ALL_RAZRED:
                        try {
                            List<Razred> razredi = Controller.getInstance().getRazredi();
                            response.setResponse(razredi);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case ADD_RAZRED:
                        try {
                            Razred razredAdd = (Razred) request.getArgument();
                            Controller.getInstance().addRazred(razredAdd);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case DELETE_RAZRED:
                        try {
                            Razred razredDel = (Razred) request.getArgument();
                            Controller.getInstance().deleteRazred(razredDel);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case UPDATE_RAZRED:
                        try {
                            Razred razredUpdate = (Razred) request.getArgument();
                            Controller.getInstance().updateRazred(razredUpdate);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case SEARCH_RAZRED:
                        try {
                            Razred razredSearch = (Razred) request.getArgument();
                            List<Razred> razredResponse = Controller.getInstance().searchRazred(razredSearch);
                            response.setResponse(razredResponse);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case GET_ALL_PREDMET:
                        try {
                            List<Predmet> predmetevi = Controller.getInstance().getPredmeti();
                            response.setResponse(predmetevi);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case ADD_PREDMET:
                        try {
                            Predmet predmetAdd = (Predmet) request.getArgument();
                            Controller.getInstance().addPredmet(predmetAdd);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case DELETE_PREDMET:
                        try {
                            Predmet predmetDel = (Predmet) request.getArgument();
                            Controller.getInstance().deletePredmet(predmetDel);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case UPDATE_PREDMET:
                        try {
                            Predmet predmetUpdate = (Predmet) request.getArgument();
                            Controller.getInstance().updatePredmet(predmetUpdate);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case SEARCH_PREDMET:
                        try {
                            Predmet predmetSearch = (Predmet) request.getArgument();
                            List<Predmet> predmetResponse = Controller.getInstance().searchPredmet(predmetSearch);
                            response.setResponse(predmetResponse);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case GET_ALL_UCENIK:
                        try {
                            List<Ucenik> ucenici = Controller.getInstance().getUcenici();
                            response.setResponse(ucenici);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case ADD_UCENIK:
                        try {
                            Ucenik ucenikAdd = (Ucenik) request.getArgument();
                            Controller.getInstance().addUcenik(ucenikAdd);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case DELETE_UCENIK:
                        try {
                            Ucenik ucenikDel = (Ucenik) request.getArgument();
                            Controller.getInstance().deleteUcenik(ucenikDel);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case UPDATE_UCENIK:
                        try {
                            Ucenik ucenikUpdate = (Ucenik) request.getArgument();
                            Controller.getInstance().updateUcenik(ucenikUpdate);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case SEARCH_UCENIK:
                        try {
                            Ucenik ucenikSearch = (Ucenik) request.getArgument();
                            List<Ucenik> ucenikResponse = Controller.getInstance().searchUcenik(ucenikSearch);
                            response.setResponse(ucenikResponse);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case GET_ALL_EVIDENCIJA:
                        try {
                            List<EvidencijaTermina> termini = Controller.getInstance().getTermini();
                            response.setResponse(termini);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case GET_ALL_STAVKA:
                        try {
                            List<StavkaEvidencijeTermina> stavke = Controller.getInstance().getStavke((int) request.getArgument());
                            response.setResponse(stavke);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case DELETE_EVIDENCIJA:
                        try {
                            EvidencijaTermina et = (EvidencijaTermina) request.getArgument();
                            Controller.getInstance().obrisiEvidencijaTermina(et);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case ADD_EVIDENCIJA:
                        try {
                            EvidencijaTermina et = (EvidencijaTermina) request.getArgument();
                            Controller.getInstance().addEvidencijaTermina(et);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case UPDATE_EVIDENCIJA:
                        try {
                            EvidencijaTermina etUpdate = (EvidencijaTermina) request.getArgument();
                            Controller.getInstance().updateET(etUpdate);
                            response.setResponse(null);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case SEARCH_EVIDENCIJA:
                        try {
                            EvidencijaTermina etSearch = (EvidencijaTermina) request.getArgument();
                            List<EvidencijaTermina> vrati = Controller.getInstance().searchET(etSearch);
                            response.setResponse(vrati);
                        } catch (Exception ex) {
                            response.setException(ex);
                        }
                        break;
                    case GET_ALL_PROF_STR_SPR:
                        try {
                            List<ProfesorStrucnaSprema> lista = Controller.getInstance().getAllProfesorStrucnaSprema();
                            response.setResponse(lista);
                        } catch (Exception e) {
                            response.setException(e);
                        }
                        break;
                    default:
                        System.out.println("Operacija ne postoji");
                }
                sender.send(response);
            } catch (Exception ex) {
                Logger.getLogger(HandleClientThread.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }

    public void stopClient() {
        stopped = true;
        try {
            socket.close();
        } catch (IOException ex) {
            Logger.getLogger(HandleClientThread.class.getName()).log(Level.SEVERE, null, ex);
        }
        interrupt();
    }

}
