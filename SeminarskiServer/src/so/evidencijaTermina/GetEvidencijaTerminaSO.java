/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.evidencijaTermina;

import domain.EvidencijaTermina;
import domain.Predmet;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author LENOVO
 */
public class GetEvidencijaTerminaSO extends AbstractSO{
    private List<EvidencijaTermina> termini;

    @Override
    protected void precondition(Object param) throws Exception {}

    @Override
    protected void executeOperation(Object param) throws Exception {
        String condition = " INNER JOIN profesor ON evidencijatermina.profesor = profesor.idProfesor " +
                   "INNER JOIN ucenik ON evidencijatermina.ucenik = ucenik.idUcenika";
        termini = (List<EvidencijaTermina>) brocker.getAll(new EvidencijaTermina(), condition);
        
    
    }

    public List<EvidencijaTermina> getTermini() {
        return termini;
    }
    
    
}

