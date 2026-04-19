package so.predmet;
import domain.Predmet;
import java.util.List;
import so.AbstractSO;

public class SearchPredmetSO extends AbstractSO {
    private List<Predmet> predmeti;

    public List<Predmet> getPredmeti() {
        return predmeti;
    }

    @Override
    protected void precondition(Object param) throws Exception {
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Predmet p = (Predmet) param;
        String condition = buildCondition(p);
        predmeti = (List<Predmet>) brocker.getAll(p, condition);
    }

    private String buildCondition(Predmet p) {
        String condition = " WHERE 1=1";
        if (p.getNaziv() != null && !p.getNaziv().isEmpty()) {
            condition += " AND naziv LIKE '%" + p.getNaziv() + "%'";
        }
        return condition;
    }
  
}
