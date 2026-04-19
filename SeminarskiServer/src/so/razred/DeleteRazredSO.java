package so.razred;
import domain.Razred;
import so.AbstractSO;

public class DeleteRazredSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null)
            throw new Exception("Razred ne sme biti null!");
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        brocker.delete((Razred) param);
    }
}