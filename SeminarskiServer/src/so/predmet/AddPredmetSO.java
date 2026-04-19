/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.predmet;

import domain.Predmet;
import so.AbstractSO;

/**
 *
 * @author LENOVO
 */
public class AddPredmetSO extends AbstractSO {
    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null || !(param instanceof Predmet)) {
            throw new Exception("Sistem ne može da doda predmet.");
        }
        Predmet k = (Predmet) param;
        if (k.getNaziv() == null || k.getNaziv().isEmpty()) {
            throw new Exception("Naziv predmeta mora biti popunjen!");
        }
        
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        brocker.add((Predmet) param);
    }
}
