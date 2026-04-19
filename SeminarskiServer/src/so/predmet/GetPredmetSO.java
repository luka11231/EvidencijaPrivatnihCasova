package so.predmet;

import domain.Predmet;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author LENOVO
 */
public class GetPredmetSO extends AbstractSO {
    private List<Predmet> predmeti;

    public List<Predmet> getPredmeti() {
        return predmeti;
    }

    @Override
    protected void precondition(Object param) throws Exception {
        //nema preduslova
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        predmeti = (List<Predmet>) brocker.getAll(param, null);
    }
}
