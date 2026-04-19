package so.razred;

import domain.Razred;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author LENOVO
 */
public class GetRazredSO extends AbstractSO {
    private List<Razred> razredi;

    public List<Razred> getRazredi() { return razredi; }

    @Override
    protected void precondition(Object param) throws Exception {}

    @Override
    protected void executeOperation(Object param) throws Exception {
        razredi = (List<Razred>) brocker.getAll(param, null);
    }
}
   
