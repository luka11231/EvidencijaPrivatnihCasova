package so.ucenik;

import domain.Ucenik;
import java.util.List;
import so.AbstractSO;

public class GetUcenikSO extends AbstractSO {
    private List<Ucenik> ucenici;

    public List<Ucenik> getUcenici() { return ucenici; }

    @Override
    protected void precondition(Object param) throws Exception {}

    @Override
    protected void executeOperation(Object param) throws Exception {
        String joinCondition = " INNER JOIN razred ON ucenik.razred = razred.idRazreda";
        ucenici = (List<Ucenik>) brocker.getAll(new Ucenik(), joinCondition);
    }
}