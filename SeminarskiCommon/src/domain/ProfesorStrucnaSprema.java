/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author LENOVO
 */
public class ProfesorStrucnaSprema implements ApstraktniDomenskiObjekat {

    private Profesor profesor;
    private StrucnaSprema strucnaSprema;
    private LocalDate datumSticanja;

    public ProfesorStrucnaSprema() {
    }

    public ProfesorStrucnaSprema(Profesor profesor, StrucnaSprema strucnaSprema, LocalDate datumSticanja) {
        this.profesor = profesor;
        this.strucnaSprema = strucnaSprema;
        this.datumSticanja = datumSticanja;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public StrucnaSprema getStrucnaSprema() {
        return strucnaSprema;
    }

    public void setStrucnaSprema(StrucnaSprema strucnaSprema) {
        this.strucnaSprema = strucnaSprema;
    }

    public LocalDate getDatumSticanja() {
        return datumSticanja;
    }

    public void setDatumSticanja(LocalDate datumSticanja) {
        this.datumSticanja = datumSticanja;
    }

    @Override
    public String toString() {
        return "ProfesorStrucnaSprema{" + "profesor=" + profesor + ", strucnaSprema=" + strucnaSprema + ", datumSticanja=" + datumSticanja + '}';
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final ProfesorStrucnaSprema other = (ProfesorStrucnaSprema) obj;
        if (!Objects.equals(this.profesor, other.profesor)) {
            return false;
        }
        if (!Objects.equals(this.strucnaSprema, other.strucnaSprema)) {
            return false;
        }
        return Objects.equals(this.datumSticanja, other.datumSticanja);
    }

    @Override
    public String vratiNazivTabele() {
        return "profesorstrucnasprema";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Profesor p = new Profesor();
            p.setIdProfesor(rs.getInt("idProfesor"));
            p.setIme(rs.getString("ime"));       
            p.setPrezime(rs.getString("prezime")); 

            StrucnaSprema ss = new StrucnaSprema();
            ss.setIdStrucnaSprema(rs.getInt("idStrucnaSprema"));
            ss.setNaziv(rs.getString("naziv"));

            // Pretpostavljam da se klasa zove ProfesorStrucnaSprema
            ProfesorStrucnaSprema pss = new ProfesorStrucnaSprema(
                    p,
                    ss,
                    rs.getDate("datumSticanja").toLocalDate()
            );
            lista.add(pss);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "idProfesor,idStrucnaSprema,datumSticanja";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return profesor.getIdProfesor() + ", " + strucnaSprema.getIdStrucnaSprema() + ", '" + datumSticanja + "'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "profesorstrucnasprema.idProfesor = " + profesor.getIdProfesor()
                + " AND profesorstrucnasprema.idStrucnaSprema = " + strucnaSprema.getIdStrucnaSprema();
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "datumSticanja = '" + datumSticanja + "'";
    }

}
