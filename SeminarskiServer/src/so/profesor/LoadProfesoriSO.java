/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.profesor;

import domain.Profesor;
import domain.Ucenik;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author LENOVO
 */
public class LoadProfesoriSO extends AbstractSO{
    List<Profesor> profesori;
    @Override
    protected void precondition(Object param) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        profesori = brocker.getAll(new Profesor(), "");
    }

    public List<Profesor> getProfesori() {
        return profesori;
    }
    
}
