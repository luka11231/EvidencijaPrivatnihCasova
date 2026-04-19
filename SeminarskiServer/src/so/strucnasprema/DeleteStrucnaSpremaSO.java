package so.strucnasprema;
import domain.StrucnaSprema;
import so.AbstractSO;

public class DeleteStrucnaSpremaSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null)
            throw new Exception("Stručna sprema ne sme biti null!");
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        brocker.delete((StrucnaSprema) param);
    }
}