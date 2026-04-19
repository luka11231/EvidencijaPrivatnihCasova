package so.profesorstrucnasprema;

import domain.ProfesorStrucnaSprema;
import java.util.List;
import so.AbstractSO;

public class GetProfesorStrucnaSpremaSO extends AbstractSO {
    private List<ProfesorStrucnaSprema> lista;
    public List<ProfesorStrucnaSprema> getLista() { 
        return lista; 
    }

    @Override
    protected void precondition(Object param) throws Exception {
        
    }

    @Override
    protected void executeOperation(Object param) throws Exception {

        String joinCondition = " INNER JOIN profesor ON profesorstrucnasprema.profesor = profesor.idProfesor "
                             + " INNER JOIN strucnasprema ON profesorstrucnasprema.strucnaSprema = strucnasprema.idStrucnaSprema";
        
        lista = (List<ProfesorStrucnaSprema>) (List<?>) brocker.getAll(new ProfesorStrucnaSprema(), joinCondition);
    }
}