/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author LENOVO
 */
public class EvidencijaTermina implements ApstraktniDomenskiObjekat {

    private int idEvidencijaTermina;
    private LocalDate datum;
    private double prosecnaOcena;
    private Profesor profesor;
    private Ucenik ucenik;
    private List<StavkaEvidencijeTermina> stavke;

    public EvidencijaTermina(int idEvidencijaTermina, LocalDate datum, double prosecnaOcena,
            Profesor profesor, Ucenik ucenik, List<StavkaEvidencijeTermina> stavke) {
        this.idEvidencijaTermina = idEvidencijaTermina;
        this.datum = datum;
        this.prosecnaOcena = prosecnaOcena;
        this.profesor = profesor;
        this.ucenik = ucenik;
        this.stavke = stavke;
    }

    public EvidencijaTermina() {
    }

    public int getIdEvidencijaTermina() {
        return idEvidencijaTermina;
    }

    public void setIdEvidencijaTermina(int idEvidencijaTermina) {
        this.idEvidencijaTermina = idEvidencijaTermina;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public double getProsecnaOcena() {
        return prosecnaOcena;
    }

    public void setProsecnaOcena(double prosecnaOcena) {
        this.prosecnaOcena = prosecnaOcena;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public Ucenik getUcenik() {
        return ucenik;
    }

    public void setUcenik(Ucenik ucenik) {
        this.ucenik = ucenik;
    }

    public List<StavkaEvidencijeTermina> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaEvidencijeTermina> stavke) {
        this.stavke = stavke;
    }

    @Override
    public String toString() {
        return "EvidencijaTermina{" + "idEvidencijaTermina=" + idEvidencijaTermina + ", datum=" + datum + ", prosecnaOcena=" + prosecnaOcena + ", profesor=" + profesor + ", ucenik=" + ucenik + ", stavke=" + stavke + '}';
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
        final EvidencijaTermina other = (EvidencijaTermina) obj;
        if (this.idEvidencijaTermina != other.idEvidencijaTermina) {
            return false;
        }
        return Objects.equals(this.datum, other.datum);
    }

    @Override
    public String vratiNazivTabele() {
        return "evidencijatermina";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Profesor p = new Profesor();
            p.setIdProfesor(rs.getInt("evidencijatermina.profesor"));
            p.setIme(rs.getString("profesor.ime"));
            p.setPrezime(rs.getString("profesor.prezime"));
            
            Ucenik u = new Ucenik();
            u.setIdUcenika(rs.getInt("evidencijatermina.ucenik"));
            u.setIme(rs.getString("ucenik.ime"));
            u.setPrezime(rs.getString("ucenik.prezime"));
            
            EvidencijaTermina et = new EvidencijaTermina();
            et.setIdEvidencijaTermina(rs.getInt("evidencijatermina.idEvidencijaTermina"));
            et.setDatum(rs.getDate("evidencijatermina.datum").toLocalDate());
            et.setProsecnaOcena(rs.getDouble("evidencijatermina.prosecnaOcena"));
            et.setProfesor(p);
            et.setUcenik(u);
            et.setStavke(new ArrayList<>()); // Inicijalizacija prazne liste

            lista.add(et);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "datum,prosecnaOcena,profesor,ucenik";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        //java.sql.Date sqlDatum = new java.sql.Date(datum.get);
        return "'" + datum + "', " + prosecnaOcena + ", " + profesor.getIdProfesor() + ", " + ucenik.getIdUcenika();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "evidencijatermina.idEvidencijaTermina = " + idEvidencijaTermina;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "datum = '" + datum + "', prosecnaOcena = " + prosecnaOcena + ", profesor = " + profesor.getIdProfesor() + ", ucenik = " + ucenik.getIdUcenika();
    }
    
    public void izracunajIsetujProsecnuOcenu() {
    if (stavke == null || stavke.isEmpty()) {
        this.prosecnaOcena = 0.0;
        return;
    }
    double suma = 0;
    for (StavkaEvidencijeTermina s : stavke) {
        suma += s.getOcena();
    }
    this.prosecnaOcena = suma / stavke.size();
}

}
