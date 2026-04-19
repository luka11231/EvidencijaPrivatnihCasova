package so.ucenik;

import domain.Ucenik;
import so.AbstractSO;

public class UpdateUcenikSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null || !(param instanceof Ucenik))
            throw new Exception("Ucenik ne sme biti null!");
        
        Ucenik u = (Ucenik) param;
        if (u.getIme() == null || u.getPrezime() == null || u.getRazred() == null)
            throw new Exception("Sva polja (ime, prezime, razred) moraju biti popunjena za izmenu!");
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        brocker.edit((Ucenik) param);
    }
}