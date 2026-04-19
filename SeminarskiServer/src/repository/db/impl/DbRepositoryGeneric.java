/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db.impl;

import domain.ApstraktniDomenskiObjekat;
import java.util.ArrayList;
import java.util.List;
import repository.db.DbConnectionFactory;
import repository.db.DbRepository;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

/**
 *
 * @author LENOVO
 */
public class DbRepositoryGeneric implements DbRepository<ApstraktniDomenskiObjekat, String> {

    @Override
    public List<ApstraktniDomenskiObjekat> getAll() throws Exception {
        
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void add(ApstraktniDomenskiObjekat t) throws Exception {
        String query = "INSERT INTO " + t.vratiNazivTabele() + " (" + t.vratiKoloneZaUbacivanje() + " ) VALUES ( " + t.vratiVrednostiZaUbacivanje() + " )";
        System.out.println(query);
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
        st.executeUpdate(query);
        st.close();
    }

    @Override
    public void edit(ApstraktniDomenskiObjekat t) throws Exception {
        String query = "UPDATE " + t.vratiNazivTabele() + " SET " + t.vratiVrednostiZaIzmenu() + " WHERE " + t.vratiPrimarniKljuc();
        System.out.println(query);
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
        st.executeUpdate(query);
        st.close();
    }

    @Override
    public void delete(ApstraktniDomenskiObjekat t) throws Exception {
        String query = "DELETE FROM " + t.vratiNazivTabele() + " WHERE " + t.vratiPrimarniKljuc();
        System.out.println(query);
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
        st.executeUpdate(query);
        st.close();
    }

    @Override
    public List<ApstraktniDomenskiObjekat> getAll(ApstraktniDomenskiObjekat t, String condition) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        String query = "SELECT * FROM " + t.vratiNazivTabele();
        if (condition != null) {
            query += condition;
        }
        System.out.println(query);
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
        ResultSet rs = st.executeQuery(query);
        lista = t.vratiListu(rs);

        rs.close();
        st.close();
        return lista;
    }

    @Override
    public ApstraktniDomenskiObjekat getById(String k) throws Exception {
        // ne koristi se
        return null;
    }

    @Override
    public int addReturnKey(ApstraktniDomenskiObjekat param) throws Exception {

        String upit = "INSERT INTO " + param.vratiNazivTabele()
                + " (" + param.vratiKoloneZaUbacivanje()
                + ") VALUES (" + param.vratiVrednostiZaUbacivanje() + ")";

        PreparedStatement ps = DbConnectionFactory.getInstance()
                .getConnection()
                .prepareStatement(upit, Statement.RETURN_GENERATED_KEYS);

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        int generatedId = -1;
        if (rs.next()) {
            generatedId = rs.getInt(1);
        }
        rs.close();
        ps.close();
        return generatedId;

    }

    @Override
    public void deleteByCondition(ApstraktniDomenskiObjekat t, String condition) throws Exception {
        String query = "DELETE FROM " + t.vratiNazivTabele() + " WHERE " + condition;
        System.out.println(query);
        Statement statement = DbConnectionFactory.getInstance().getConnection().createStatement();
        statement.executeUpdate(query);
        statement.close();
    }

    @Override
    public List<ApstraktniDomenskiObjekat> getAll(ApstraktniDomenskiObjekat t, String join, String prefix) throws Exception {
        String query = "SELECT " + (prefix != null ? prefix : "*") + " FROM " + t.vratiNazivTabele();
        if (join != null) {
            query += join;
        }
        System.out.println(query);

        Statement statement = DbConnectionFactory.getInstance().getConnection().createStatement();
        ResultSet rs = statement.executeQuery(query);
        List<ApstraktniDomenskiObjekat> list = t.vratiListu(rs);
        rs.close();
        statement.close();
        return list;
    }

}
