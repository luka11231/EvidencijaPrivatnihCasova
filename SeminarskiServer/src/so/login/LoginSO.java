/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.login;

import domain.Profesor;
import java.util.List;
import so.AbstractSO;

/**
 *
 * @author LENOVO
 */
public class LoginSO extends AbstractSO {

    private Profesor profesor;

    @Override
    protected void precondition(Object param) throws Exception {
        if(param==null || !(param instanceof Profesor)){
            throw new Exception("Sistem nije mogao da pronadje profesora");
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        List<Profesor> sviProfesori = brocker.getAll((Profesor) param, null);
        System.out.println("KLASA LoginSO" + sviProfesori);
        if (sviProfesori.contains((Profesor) param)) {
            for (Profesor p : sviProfesori) {
                if (p.equals((Profesor) param)) {
                    profesor = p;
                    return;
                }
            }
        } else {
            profesor = null;
        }
    }

    public Profesor getProfesor() {
        return profesor;
    }

}
