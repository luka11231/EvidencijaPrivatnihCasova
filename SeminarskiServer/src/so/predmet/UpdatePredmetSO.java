package so.predmet;

import domain.Predmet;
import so.AbstractSO;

/**
 *
 * @author LENOVO
 */
public class UpdatePredmetSO extends AbstractSO {
    
    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null || !(param instanceof Predmet)) {
            throw new Exception("Sistem ne može da zapamti izmenu predmeta.");
        }
        Predmet p = (Predmet) param;
        if (p.getNaziv() == null || p.getNaziv().isEmpty()) {
            throw new Exception("Naziv predmeta mora biti popunjen!");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        brocker.edit((Predmet) param);
    }    
}
