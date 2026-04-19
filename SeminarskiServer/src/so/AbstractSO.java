/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package so;

import java.sql.SQLException;
import repository.Repository;
import repository.db.DbRepository;
import repository.db.impl.DbRepositoryGeneric;

/**
 *
 * @author LENOVO
 */
public abstract class AbstractSO {

    protected final Repository brocker;

    public AbstractSO() {
        this.brocker = new DbRepositoryGeneric();
    }
    
    public void execute(Object param) throws Exception {
        try {
            precondition(param);
            startTransaction();
            executeOperation(param);
            commitTransaction();
            System.out.println("Uspesno izvrsena operacija!!!");
        } catch (Exception exception) {
            rollbackTransaction();
            throw exception;
        }finally{
            //stopTransaction();
        }
    }
    
    protected abstract void precondition(Object param)throws Exception;

    protected abstract void executeOperation(Object param) throws Exception;

    private void startTransaction() throws Exception {
        ((DbRepository) brocker).connect();
    }

    protected void commitTransaction() throws Exception{
         ((DbRepository) brocker).commit();
    }

    protected void rollbackTransaction() throws Exception {
        ((DbRepository) brocker).rollback();
    }
    
    private void stopTransaction() throws Exception {
        ((DbRepository) brocker).disconnect();
    }
}
