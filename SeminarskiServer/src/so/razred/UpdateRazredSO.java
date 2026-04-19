package so.razred;
import domain.Razred;
import so.AbstractSO;

public class UpdateRazredSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null || !(param instanceof Razred))
            throw new Exception("Razred ne sme biti null!");
        Razred r = (Razred) param;
        if (r.getNaziv() == null || r.getNaziv().isEmpty())
            throw new Exception("Naziv razreda mora biti popunjen!");
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        brocker.edit((Razred) param);
    }
}