package so.strucnasprema;
import domain.StrucnaSprema;
import so.AbstractSO;

public class UpdateStrucnaSpremaSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        if (param == null || !(param instanceof StrucnaSprema))
            throw new Exception("Stručna sprema ne sme biti null!");
        StrucnaSprema ss = (StrucnaSprema) param;
        if (ss.getNaziv() == null || ss.getNaziv().isEmpty())
            throw new Exception("Naziv stručne spreme mora biti popunjen!");
        if (ss.getOpis()== null || ss.getOpis().isEmpty())
            throw new Exception("Opis stručne spreme mora biti popunjen!");
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        brocker.edit((StrucnaSprema) param);
    }
}