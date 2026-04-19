/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.profesor;

import domain.Profesor;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author LENOVO
 */
public class SearchProfesorSO extends AbstractSO {
    
    private List<Profesor> profesori;
    
    public List<Profesor> getProfesori() {
        return profesori;
    }
    
    @Override
    protected void precondition(Object param) throws Exception {
        //nema preduslova
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        Profesor p = (Profesor) param;
        String condition = buildCondition(p);
        System.out.println("so.profesor.SearchProfesorSO.executeOperation()" + condition); 
        profesori = (List<Profesor>) brocker.getAll(p, condition);
    }
       
    private String buildCondition(Profesor p) {
        String condition = " WHERE 1=1";
        if (p.getIme() != null && !p.getIme().isEmpty()) {
            condition += " AND ime LIKE '%" + p.getIme() + "%'";
        }
        if (p.getPrezime() != null && !p.getPrezime().isEmpty()) {
            condition += " AND prezime LIKE '%" + p.getPrezime() + "%'";
        }
        return condition;
    } 
    
}
