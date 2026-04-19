/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package repository;

import domain.ApstraktniDomenskiObjekat;
import domain.EvidencijaTermina;
import domain.StavkaEvidencijeTermina;
import java.util.List;

/**
 *
 * @author LENOVO
 */
public interface Repository<T, K> {
    List<T> getAll() throws Exception;
    List<T> getAll(T t, K k) throws Exception;
    void add(T t) throws Exception;
    void edit(T t) throws Exception;
    void delete(T t) throws Exception;
    T getById(K k) throws Exception;
    int addReturnKey(T t) throws Exception;
    public void deleteByCondition(T t, K k) throws Exception;
    List<T> getAll(T t, K join, K prefix) throws Exception;

    
}
