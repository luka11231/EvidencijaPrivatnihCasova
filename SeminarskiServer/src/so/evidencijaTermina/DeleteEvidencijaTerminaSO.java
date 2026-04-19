/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.evidencijaTermina;

import domain.EvidencijaTermina;
import domain.StavkaEvidencijeTermina;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author LENOVO
 */
public class DeleteEvidencijaTerminaSO extends AbstractSO{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param==null || !(param instanceof EvidencijaTermina)){
            throw new Exception("Sistem ne moze da obrise evidenciju termina");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        EvidencijaTermina et = (EvidencijaTermina) param;
        
        //List<StavkaEvidencijeTermina> stavke = et.getStavke();
        //for (StavkaEvidencijeTermina s : stavke) {
        //    s.setEvidencijaTermina(et);
        //    brocker.delete(s);
        //}
        
        brocker.delete(et);
    }
    
}
