package so.strucnasprema;
import domain.StrucnaSprema;
import java.util.List;
import so.AbstractSO;

public class SearchStrucnaSpremaSO extends AbstractSO {
    private List<StrucnaSprema> strucneSprema;

    public List<StrucnaSprema> getStrucneSprema() { return strucneSprema; }

    @Override
    protected void precondition(Object param) throws Exception {}

    @Override
    protected void executeOperation(Object param) throws Exception {
        StrucnaSprema ss = (StrucnaSprema) param;
        String condition = " WHERE 1=1";
        if (ss.getNaziv() != null && !ss.getNaziv().isEmpty())
            condition += " AND naziv LIKE '%" + ss.getNaziv() + "%'";
        strucneSprema = (List<StrucnaSprema>) brocker.getAll(ss, condition);
    }
}