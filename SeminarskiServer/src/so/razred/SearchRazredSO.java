package so.razred;
import domain.Razred;
import java.util.List;
import so.AbstractSO;

public class SearchRazredSO extends AbstractSO {
    private List<Razred> razredi;

    public List<Razred> getRazredi() { return razredi; }

    @Override
    protected void precondition(Object param) throws Exception {}

    @Override
    protected void executeOperation(Object param) throws Exception {
        Razred r = (Razred) param;
        String condition = " WHERE 1=1";
        if (r.getNaziv() != null && !r.getNaziv().isEmpty())
            condition += " AND naziv LIKE '%" + r.getNaziv() + "%'";
        razredi = (List<Razred>) brocker.getAll(r, condition);
    }
}