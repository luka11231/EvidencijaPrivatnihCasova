/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.evidencijaTermina;

import domain.EvidencijaTermina;
import domain.StavkaEvidencijeTermina;
import domain.Ucenik;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author LENOVO
 */
public class AddEvidencijaTerminaSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null || !(param instanceof EvidencijaTermina)) {
            throw new Exception("Evidemcija termina ne sme biti null!");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        EvidencijaTermina e = (EvidencijaTermina) param;
        e.izracunajIsetujProsecnuOcenu();
        int idEvidencijaTermina = brocker.addReturnKey(e);
        e.setIdEvidencijaTermina(idEvidencijaTermina); 

        List<StavkaEvidencijeTermina> stavke = e.getStavke();
        int brojac = 1;
        for (StavkaEvidencijeTermina s : stavke) {
            s.setEvidencijaTermina(e);
            s.setRbrStavke(brojac++);
            brocker.add(s);
        }
    }

}
