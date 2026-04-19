package so.evidencijaTermina;


import domain.ApstraktniDomenskiObjekat;
import domain.EvidencijaTermina;
import java.util.ArrayList;
import java.util.List;
import so.AbstractSO;

public class SearchEvidencijaTerminaSO extends AbstractSO {
    private List<EvidencijaTermina> evidencije;

    public List<EvidencijaTermina> getEvidencije() {
        return evidencije;
    }

    @Override
    protected void precondition(Object param) throws Exception {}
    
    @Override
    protected void executeOperation(Object param) throws Exception {
        EvidencijaTermina filter = (EvidencijaTermina) param;

        String joinBase = " JOIN profesor ON evidencijatermina.profesor = profesor.idProfesor"
                + " JOIN ucenik ON evidencijatermina.ucenik = ucenik.idUcenika";

        //String joinKurs = filter.getKurs() != null ? " JOIN stavka_et ON stavka_et.et = evidencija_termina.idET" : "";

        List<String> uslovi = new ArrayList<>();

        if (filter.getProfesor()!= null) 
            uslovi.add("evidencijatermina.profesor = " + filter.getProfesor().getIdProfesor());
        if (filter.getUcenik()!= null) 
            uslovi.add("evidencijatermina.ucenik = " + filter.getUcenik().getIdUcenika());
        //if (filter.getKurs() != null) 
          //  uslovi.add("stavka_et.kurs = " + filter.getKurs().getIdKurs());

        String where = uslovi.isEmpty() ? "" : " WHERE " + String.join(" AND ", uslovi);

        String join = joinBase + where;

        String prefix = "DISTINCT evidencijatermina.*, "
                + "profesor.idProfesor, profesor.ime, profesor.prezime, "
                + "ucenik.idUcenika, ucenik.ime, ucenik.prezime";

        
        List<ApstraktniDomenskiObjekat> result = brocker.getAll(new EvidencijaTermina(), join, prefix);
        evidencije = (List<EvidencijaTermina>) (List<?>) result;
    }
}