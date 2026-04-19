package so.ucenik;

import domain.Ucenik;
import java.util.List;
import so.AbstractSO;

public class SearchUcenikSO extends AbstractSO {
    private List<Ucenik> ucenici;

    public List<Ucenik> getUcenici() { return ucenici; }

    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null || !(param instanceof Ucenik))
            throw new Exception("Parametar za pretragu mora biti objekat Ucenik!");
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Ucenik u = (Ucenik) param;
        String condition = " INNER JOIN razred ON ucenik.razred = razred.idRazreda WHERE 1=1";
        
        if (u.getIme() != null && !u.getIme().isEmpty())
            condition += " AND ucenik.ime LIKE '%" + u.getIme() + "%'";
            
        if (u.getPrezime() != null && !u.getPrezime().isEmpty())
            condition += " AND ucenik.prezime LIKE '%" + u.getPrezime() + "%'";
            
        // getAll će pozvati tvoju metodu vratiListu(rs)
        ucenici = (List<Ucenik>) (List<?>) brocker.getAll(u, condition);
    }
}