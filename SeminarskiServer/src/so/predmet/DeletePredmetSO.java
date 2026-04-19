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
public class DeletePredmetSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null) {
            throw new Exception("Sistem ne može da obriše predmet.");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        brocker.delete((Predmet) param);
    }
}
