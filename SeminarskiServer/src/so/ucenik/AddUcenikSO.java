package so.ucenik;

import domain.Ucenik;
import so.AbstractSO;

public class AddUcenikSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null || !(param instanceof Ucenik))
            throw new Exception("Ucenik ne sme biti null!");
        
        Ucenik u = (Ucenik) param;
        if (u.getIme() == null || u.getIme().isEmpty())
            throw new Exception("Ime ucenika mora biti popunjeno!");
        if (u.getPrezime() == null || u.getPrezime().isEmpty())
            throw new Exception("Prezime ucenika mora biti popunjeno!");
        if (u.getRazred() == null || u.getRazred().getIdRazreda() <= 0)
            throw new Exception("Ucenik mora imati dodeljen validan razred!");
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        brocker.add((Ucenik) param);
    }
}