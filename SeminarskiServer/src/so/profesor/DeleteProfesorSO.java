/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.profesor;

import domain.Profesor;
import so.AbstractSO;

/**
 *
 * @author LENOVO
 */
public class DeleteProfesorSO extends AbstractSO{

    @Override
    protected void precondition(Object param) throws Exception {
        if(param==null || !(param instanceof Profesor)){
            throw new Exception("Sistem nije mogao da obrise profesora");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        brocker.delete((Profesor)param);
    }
    
}
