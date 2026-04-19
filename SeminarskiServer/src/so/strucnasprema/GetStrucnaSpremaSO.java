package so.strucnasprema;
import domain.StrucnaSprema;
import java.util.List;
import so.AbstractSO;

public class GetStrucnaSpremaSO extends AbstractSO {
    private List<StrucnaSprema> strucneSprema;

    public List<StrucnaSprema> getStrucneSprema() { return strucneSprema; }

    @Override
    protected void precondition(Object param) throws Exception {}

    @Override
    protected void executeOperation(Object param) throws Exception {
        strucneSprema = (List<StrucnaSprema>) brocker.getAll(param, null);
    }
}