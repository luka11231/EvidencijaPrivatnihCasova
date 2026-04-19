/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.stavkaEvidencijeTermina;

import domain.StavkaEvidencijeTermina;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author LENOVO
 */
public class GetStavkaEvidencijeTerminaSO extends AbstractSO{
    List<StavkaEvidencijeTermina> stavke;
    
    @Override
    protected void precondition(Object param) throws Exception {
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        String condition = " INNER JOIN predmet ON stavkaevidencijetermina.predmet = predmet.idPredmet" +
                       " WHERE stavkaevidencijetermina.evidencijaTermina = " + (int)param;
        stavke = brocker.getAll(new StavkaEvidencijeTermina(), condition);
    }

    public List<StavkaEvidencijeTermina> getStavke() {
        return stavke;
    }
    
    
    
}
