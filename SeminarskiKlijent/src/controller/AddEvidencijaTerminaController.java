/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import client.communication.Communication;
import domain.EvidencijaTermina;
import domain.Predmet;
import domain.Profesor;
import domain.StavkaEvidencijeTermina;
import domain.Ucenik;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import view.components.TableModelStavkaEvidencijeTermina;
import view.components.TableModelTermini;
import view.form.AddEvidencijaTerminaFrm;
import view.form.AddUcenikFrm;
import view.form.FrmMode;

/**
 *
 * @author LENOVO
 */
public class AddEvidencijaTerminaController {

    private final AddEvidencijaTerminaFrm form;
    private FrmMode mod;

    public AddEvidencijaTerminaController(AddEvidencijaTerminaFrm form) {
        this.form = form;
        addActionListeners();
    }

    private void addActionListeners() {
        form.dodajStavkuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodaj(e);
            }

        });
        form.obrisiStavkuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                obrisi(e);
            }

        });
        form.dodajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dodajEvidenciju(e);
            }

        });
        form.addBtnObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    
                    EvidencijaTermina et = (EvidencijaTermina) coordinator.Coordinator.getInstance().getParam("evidencijaTermina");

                    if (et == null || et.getIdEvidencijaTermina() == 0) {
                        JOptionPane.showMessageDialog(form, "Sistem ne može da obriše evidenciju koja nije sačuvana u bazi.", "Greška", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    Communication.getInstance().obrisiTermin(et);
                    JOptionPane.showMessageDialog(form, "Sistem je obrisao evidenciju termina.", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                    form.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(form, "Sistem ne može da obriše evidenciju termina.", "Greška", JOptionPane.ERROR_MESSAGE);
                    Logger.getLogger(AddEvidencijaTerminaController.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }

    public void setForm() {
        /*TableModelStavkaEvidencijeTermina m = new TableModelStavkaEvidencijeTermina(new ArrayList<StavkaEvidencijeTermina>());
        form.getjTable1().setModel(m);
        popuniComboBoxeve();
        form.setVisible(true);
        Profesor ulogovani = coordinator.Coordinator.getInstance().getUlogovani();
        String imePrezime = ulogovani.getIme() + "" + ulogovani.getPrezime();
        form.getTxtProfesor().setText(imePrezime);*/
        setForm(FrmMode.ADD);
    }

    private void popuniComboBoxeve() {
        try {

            List<Ucenik> ucenici = Communication.getInstance().loadUcenici();
            List<Predmet> predmeti = Communication.getInstance().loadPredmet();

            form.getCmbUcenik().removeAllItems();
            form.getCmbPredmet().removeAllItems();

            for (Ucenik u : ucenici) {
                form.getCmbUcenik().addItem(u);
            }

            for (Predmet p : predmeti) {
                form.getCmbPredmet().addItem(p);
            }

            form.getCmbUcenik().setSelectedIndex(-1);
            form.getCmbPredmet().setSelectedIndex(-1);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(form, "Greška pri učitavanju podataka za izbor: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private void dodaj(ActionEvent e) {
        Predmet p = (Predmet) form.getCmbPredmet().getSelectedItem();
        if (form.getTxtOcena().getText().isEmpty()) {
            JOptionPane.showMessageDialog(form, "Morate uneti ocenu!", "Greška", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int ocena = Integer.parseInt(form.getTxtOcena().getText());
        String oblast = form.getTxtOblast().getText();
        boolean polozio = ocena > 1;

        StavkaEvidencijeTermina s = new StavkaEvidencijeTermina();
        s.setOblast(oblast);
        s.setPredmet(p);
        s.setOcena(ocena);
        s.setPolozio(polozio);

        TableModelStavkaEvidencijeTermina mo = (TableModelStavkaEvidencijeTermina) form.getjTable1().getModel();
        mo.dodajStavku(s);

        EvidencijaTermina et = new EvidencijaTermina();
        et.setStavke(mo.getLista());
        et.izracunajIsetujProsecnuOcenu();

        form.getTxtProsecnaOcena().setText(String.valueOf(et.getProsecnaOcena()));

    }

    private void obrisi(ActionEvent e) {
        int red = form.getjTable1().getSelectedRow();
        if (red == -1) {
            JOptionPane.showMessageDialog(form, "Izaberite stavku.", "Greška", JOptionPane.ERROR_MESSAGE);
            return;
        } else {
            TableModelStavkaEvidencijeTermina mo = (TableModelStavkaEvidencijeTermina) form.getjTable1().getModel();
            //StavkaEvidencijeTermina st = mo.getLista().get(red);
            mo.obrisiStavku(red);
        }
    }

    private void dodajEvidenciju(ActionEvent e) {
        try {
            EvidencijaTermina et = new EvidencijaTermina();
            TableModelStavkaEvidencijeTermina mo = (TableModelStavkaEvidencijeTermina) form.getjTable1().getModel();
            List<StavkaEvidencijeTermina> stavke = mo.getLista();
            et.setStavke(stavke);
            et.setProfesor(coordinator.Coordinator.getInstance().getUlogovani());
            et.setUcenik((Ucenik) form.getCmbUcenik().getSelectedItem());
            String datumString = form.getTxtDatum().getText();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            LocalDate datum = LocalDate.parse(datumString, formatter);
            et.setDatum(datum);
            if (mod == FrmMode.ADD) {
                Communication.getInstance().dodajEvidencijaTermina(et);
                JOptionPane.showMessageDialog(form, "Sistem je uspesno kreirao evidenciju termina", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                //form.dispose();
            } else {
                EvidencijaTermina existing = (EvidencijaTermina) coordinator.Coordinator.getInstance().getParam("evidencijaTermina");
                if (existing != null) {
                    et.setIdEvidencijaTermina(existing.getIdEvidencijaTermina());
                    Communication.getInstance().updateET(et);
                    JOptionPane.showMessageDialog(form, "Evidencija je uspešno izmenjena.", "Izmena", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(form, "Sistem ne moze zapamti evidenciju termina", "Greska", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void setForm(FrmMode frmMode) {
        this.mod = frmMode;
        popuniComboBoxeve();
        form.getTxtProfesor().setEditable(false);
        form.getTxtProsecnaOcena().setEditable(false);

        Profesor ulogovani = coordinator.Coordinator.getInstance().getUlogovani();
        String imePrezime = ulogovani.getIme() + " " + ulogovani.getPrezime();
        form.setVisible(true);
        form.getTxtProfesor().setText(imePrezime);
        List<StavkaEvidencijeTermina> praznaLista = new ArrayList<>();
        TableModelStavkaEvidencijeTermina mo = new TableModelStavkaEvidencijeTermina(praznaLista);
        form.getjTable1().setModel(mo);
        if (frmMode == FrmMode.UPDATE) {
            EvidencijaTermina et = (EvidencijaTermina) coordinator.Coordinator.getInstance().getParam("evidencijaTermina");
            mo.setLista(et.getStavke());

            form.getCmbUcenik().setSelectedItem(et.getUcenik());
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd.MM.yyyy");
            String formatiranDatum = et.getDatum().format(dtf);
            form.getTxtDatum().setText(formatiranDatum);
            form.getTxtProsecnaOcena().setText(String.valueOf(et.getProsecnaOcena()));
        }

    }

}
