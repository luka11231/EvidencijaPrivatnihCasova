package so.ucenik;

import domain.Ucenik;
import so.AbstractSO;

public class DeleteUcenikSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null || !(param instanceof Ucenik))
            throw new Exception("Ucenik ne sme biti null!");
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        brocker.delete((Ucenik) param);
    }
}