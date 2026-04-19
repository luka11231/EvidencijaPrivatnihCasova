package so.evidencijaTermina;

import domain.EvidencijaTermina;
import domain.StavkaEvidencijeTermina;
import domain.StavkaEvidencijeTermina;
import so.AbstractSO;

public class UpdateEvidencijaTerminaSO extends AbstractSO {
    
    @Override
    protected void precondition(Object param) throws Exception {
    
        if (param == null || !(param instanceof EvidencijaTermina))
            throw new Exception("EvidencijaTermina ne sme biti null!");
        
        EvidencijaTermina et = (EvidencijaTermina) param;
        
        if (et.getDatum() == null) 
            throw new Exception("Datum je obavezan!");
        if (et.getProfesor() == null) 
            throw new Exception("Profesor je obavezan!");
        if (et.getUcenik()== null) 
            throw new Exception("Ucenik je obavezan!");
        
        if (param == null || !(param instanceof EvidencijaTermina))
            throw new Exception("EvidencijaTermina ne sme biti null!");        
        
        
        }
        @Override
        protected void executeOperation(Object param) throws Exception {
            EvidencijaTermina et = (EvidencijaTermina) param;
            //et.izracunajIsetujProsecnuOcenu();
            brocker.edit(et);
            StavkaEvidencijeTermina pomocna = new StavkaEvidencijeTermina();
            pomocna.setEvidencijaTermina(et);
            brocker.deleteByCondition(pomocna, "evidencijaTermina=" + et.getIdEvidencijaTermina());
            int brojac = 1;
            for (StavkaEvidencijeTermina stavka : et.getStavke()) {
                stavka.setEvidencijaTermina(et);
                stavka.setRbrStavke(brojac++);
                brocker.add(stavka);
            }
        }
}




