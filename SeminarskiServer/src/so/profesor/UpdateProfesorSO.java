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
public class UpdateProfesorSO extends AbstractSO {

    @Override
    protected void precondition(Object param) throws Exception {
        
        if(param==null || !(param instanceof Profesor)){
            throw new Exception("Sistem ne može da doda predavača.");
        }
        
        Profesor profesor = (Profesor) param;
        if (profesor.getIme()==null || profesor.getIme().isEmpty()) {
            throw new Exception("Polje ime mora biti popunjneno.");            
        }
        if (profesor.getPrezime()==null || profesor.getPrezime().isEmpty()) {
            throw new Exception("Polje prezime mora biti popunjneno.");            
        }
        if (profesor.getTelefon()==null || profesor.getTelefon().isEmpty() || !profesor.getTelefon().startsWith("+")) {
            throw new Exception("Polje telefon mora biti popunjneno u formatu +381xxx");            
        }
        if (profesor.getEmail()==null || profesor.getEmail().isEmpty() || !profesor.getEmail().contains("@")) {
            throw new Exception("Polje email mora biti popunjneno u ispravnom formatu npr. primer@email.com");            
        }
        if (profesor.getKorisnickoIme()==null || profesor.getKorisnickoIme().isEmpty()) {
            throw new Exception("Polje username mora biti popunjneno.");            
        }
        if (profesor.getSifra()==null || profesor.getSifra().isEmpty() || profesor.getSifra().length()<8) {
            throw new Exception("Polje password mora biti popunjneno i imati 8 ili vise karaktera.");            
        }
    }

    @Override
    protected void executeOperation(Object param) throws Exception {
        brocker.edit((Profesor)param);
    }
    
}
