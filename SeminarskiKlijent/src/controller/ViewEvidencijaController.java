/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import client.communication.Communication;
import domain.EvidencijaTermina;
import domain.StavkaEvidencijeTermina;
import domain.Ucenik;
import domain.Predmet;
import domain.Profesor;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import view.components.TableModelProfesori;
import view.components.TableModelStavkaEvidencijeTermina;
import view.form.ViewEvidencijaFrm;
import view.components.TableModelTermini;
import view.form.FrmMode;

public class ViewEvidencijaController {

    private final ViewEvidencijaFrm frm;

    public ViewEvidencijaController(ViewEvidencijaFrm frm) {
        this.frm = frm;
        addActionListener();
        addMouseListener();
    }

    public void setForm() throws Exception {
        pripremiFormu();
        loadCombos();
        frm.setVisible(true);
    }

    private void loadCombos() {
        try {
            List<Profesor> profesori = Communication.getInstance().loadProfesori();
            frm.getCmbProfesor().removeAllItems();
            for (Profesor p : profesori) {
                frm.getCmbProfesor().addItem(p);
            }
            frm.getCmbProfesor().setSelectedIndex(-1);

            List<Ucenik> ucenici = Communication.getInstance().loadUcenici();
            frm.getCmbUcenik().removeAllItems();
            for (Ucenik u : ucenici) {
                frm.getCmbUcenik().addItem(u);
            }
            frm.getCmbUcenik().setSelectedIndex(-1);

            List<Predmet> predmeti = Communication.getInstance().loadPredmet();
            frm.getCmbPredmet().removeAllItems();
            for (Predmet p : predmeti) {
                frm.getCmbPredmet().addItem(p);
            }
            frm.getCmbPredmet().setSelectedIndex(-1);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frm, "Greška pri učitavanju podataka!", "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void pripremiFormu() throws Exception {
        List<EvidencijaTermina> termini = Communication.getInstance().ucitajEvidencijeTermina();
        popuniProseke(termini);
        TableModelTermini model = new TableModelTermini(termini);
        frm.getTblTermini().setModel(model);

        List<StavkaEvidencijeTermina> stavke = new ArrayList<>();
        System.out.println("KlasaViewEvidencijaController" + stavke);
        TableModelStavkaEvidencijeTermina modelS = new TableModelStavkaEvidencijeTermina(stavke);
        frm.getTblStavke().setModel(modelS);
    }

    private void addMouseListener() {
        frm.getTblTermini().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int red = frm.getTblTermini().getSelectedRow();
                if (red != -1) {
                    TableModelTermini modelTermini = (TableModelTermini) frm.getTblTermini().getModel();
                    EvidencijaTermina termin = modelTermini.getLista().get(red);

                    try {
                        List<StavkaEvidencijeTermina> stavke = Communication.getInstance().ucitajStavke(termin.getIdEvidencijaTermina());
                        TableModelStavkaEvidencijeTermina modelStavke = new TableModelStavkaEvidencijeTermina(stavke);
                        frm.getTblStavke().setModel(modelStavke);
                    } catch (Exception ex) {
                        Logger.getLogger(ViewEvidencijaController.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }
            }

        });

    }

    private void addActionListener() {

        frm.addBtnObrisiActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = frm.getTblTermini().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(frm, "Sistem ne moze da obriše evidenciju termina", "Greska", JOptionPane.ERROR_MESSAGE);
                } else {
                    try {
                        TableModelTermini modelTermini = (TableModelTermini) frm.getTblTermini().getModel();
                        EvidencijaTermina t = modelTermini.getLista().get(red);

                        List<StavkaEvidencijeTermina> stavke = Communication.getInstance().ucitajStavke(t.getIdEvidencijaTermina());
                        t.setStavke(stavke);

                        try {
                            Communication.getInstance().obrisiTermin(t);
                            JOptionPane.showMessageDialog(frm, "Sistem je uspesno obrisao evidenciju termina", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                            pripremiFormu();
                        } catch (Exception exc) {
                            JOptionPane.showMessageDialog(frm, "Sistem ne moze da obrise evidenciju termina", "Greska", JOptionPane.ERROR_MESSAGE);
                        }

                    } catch (Exception ex) {
                        Logger.getLogger(ViewEvidencijaController.class.getName()).log(Level.SEVERE, null, ex);
                    }

                }
            }
        });
        frm.addBtnIzmeniActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = frm.getTblTermini().getSelectedRow();
                if (red == -1) {
                    JOptionPane.showMessageDialog(frm, "Sistem ne moze da obrise evidenciju termina", "Greska", JOptionPane.ERROR_MESSAGE);
                } else {

                    try {
                        TableModelTermini mtr = (TableModelTermini) frm.getTblTermini().getModel();
                        EvidencijaTermina et = mtr.getLista().get(red);

                        List<StavkaEvidencijeTermina> stavke = Communication.getInstance().ucitajStavke(et.getIdEvidencijaTermina());
                        et.setStavke(stavke);
                        coordinator.Coordinator.getInstance().addParam("evidencijaTermina", et);
                        coordinator.Coordinator.getInstance().updateEvidencijaTermina();

                    } catch (Exception ex) {
                        Logger.getLogger(ViewEvidencijaController.class.getName()).log(Level.SEVERE, null, ex);
                    }

                }
            }
        });
        frm.addBtnSearchActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                search();
            }
        });

        frm.addBtnResetActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    resetSearch();
                } catch (Exception ex) {
                    Logger.getLogger(ViewEvidencijaController.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });

    }

    private void search() {
        try {
            Profesor profesor = (Profesor) frm.getCmbProfesor().getSelectedItem();
            Ucenik ucenik = (Ucenik) frm.getCmbUcenik().getSelectedItem();
            Predmet predmet = (Predmet) frm.getCmbPredmet().getSelectedItem();

            List<EvidencijaTermina> evidencije
                    = Communication.getInstance().searchET(profesor, ucenik);
            if (predmet != null) {
                List<EvidencijaTermina> filtriraneEvidencije = new ArrayList<>();
                for (EvidencijaTermina et : evidencije) {

                    List<StavkaEvidencijeTermina> stavke = Communication.getInstance().ucitajStavke(et.getIdEvidencijaTermina());

                    for (StavkaEvidencijeTermina stavka : stavke) {
                        if (stavka.getPredmet().equals(predmet)) {
                            filtriraneEvidencije.add(et);
                            break; //Prelazak na sledecu evidenciju
                        }
                    }
                }
                evidencije = filtriraneEvidencije;
            }
            popuniProseke(evidencije);
            JOptionPane.showMessageDialog(frm, "Sistem je nasao evidencije termina po zadatim kriterijumima!", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
            frm.getTblTermini().setModel(new TableModelTermini(evidencije));
            frm.getTblStavke().setModel(new TableModelStavkaEvidencijeTermina(null));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(frm, "Sistem ne moze da nadje evidenciju termina po zadatim kriterijumima!", "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetSearch() throws Exception {
        frm.getCmbProfesor().setSelectedIndex(-1);
        frm.getCmbUcenik().setSelectedIndex(-1);
        pripremiFormu();
        frm.getTblStavke().setModel(new TableModelStavkaEvidencijeTermina(null));
    }

    private void popuniProseke(List<EvidencijaTermina> lista) throws Exception {
        for (EvidencijaTermina et : lista) {
            List<StavkaEvidencijeTermina> stavke = Communication.getInstance().ucitajStavke(et.getIdEvidencijaTermina());
            if (stavke != null && !stavke.isEmpty()) {
                double suma = 0;
                for (StavkaEvidencijeTermina s : stavke) {
                    suma += s.getOcena();
                }
                et.setProsecnaOcena(suma / stavke.size());
            } else {
                et.setProsecnaOcena(0.0);
            }
        }
    }
}
