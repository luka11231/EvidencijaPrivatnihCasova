/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author LENOVO
 */
public class Ucenik implements ApstraktniDomenskiObjekat {

    private int idUcenika;
    private String ime;
    private String prezime;
    private String email;
    private Razred razred;

    public Ucenik() {
    }

    public Ucenik(int idUcenika, String ime, String prezime, String email, Razred razred) {
        this.idUcenika = idUcenika;
        this.ime = ime;
        this.prezime = prezime;
        this.email = email;
        this.razred = razred;
    }

    public int getIdUcenika() {
        return idUcenika;
    }

    public void setIdUcenika(int idUcenika) {
        this.idUcenika = idUcenika;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Razred getRazred() {
        return razred;
    }

    public void setRazred(Razred razred) {
        this.razred = razred;
    }

    @Override
    public String toString() {
        return ime + " " + prezime;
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
        final Ucenik other = (Ucenik) obj;
        if (this.idUcenika != other.idUcenika) {
            return false;
        }
        if (!Objects.equals(this.ime, other.ime)) {
            return false;
        }
        return Objects.equals(this.prezime, other.prezime);
    }

    @Override
    public String vratiNazivTabele() {
       
        return "ucenik";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Ucenik u = new Ucenik();
            
            u.setIdUcenika(rs.getInt("ucenik.idUcenika"));
            u.setIme(rs.getString("ucenik.ime"));
            u.setPrezime(rs.getString("ucenik.prezime"));
            u.setEmail(rs.getString("ucenik.email"));

            Razred r = new Razred();
            r.setIdRazreda(rs.getInt("razred.idRazreda"));
            r.setNaziv(rs.getString("razred.naziv"));

            u.setRazred(r);
            lista.add(u);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime, prezime, email, razred";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + ime + "', '" + prezime + "', '" + email + "', " + razred.getIdRazreda();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "ucenik.idUcenika = " + idUcenika;
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "ime = '" + ime + "', prezime = '" + prezime + "', email = '" + email + "', razred = " + razred.getIdRazreda();
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
