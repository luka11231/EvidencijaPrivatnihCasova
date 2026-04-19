/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author LENOVO
 */
public class StavkaEvidencijeTermina implements ApstraktniDomenskiObjekat {

    private EvidencijaTermina evidencijaTermina;
    private int rbrStavke;
    private String oblast;
    private int ocena;
    private boolean polozio;
    private Predmet predmet;

    public StavkaEvidencijeTermina() {
    }

    public StavkaEvidencijeTermina(EvidencijaTermina evidencijaTermina, int rbrStavke, String oblast
            , int ocena, boolean polozio, Predmet predmet) {
        this.evidencijaTermina = evidencijaTermina;
        this.rbrStavke = rbrStavke;
        this.oblast = oblast;
        this.ocena = ocena;
        this.polozio = polozio;
        this.predmet = predmet;
    }

    public EvidencijaTermina getEvidencijaTermina() {
        return evidencijaTermina;
    }

    public void setEvidencijaTermina(EvidencijaTermina evidencijaTermina) {
        this.evidencijaTermina = evidencijaTermina;
    }

    public int getRbrStavke() {
        return rbrStavke;
    }

    public void setRbrStavke(int rbrStavke) {
        this.rbrStavke = rbrStavke;
    }

    public String getOblast() {
        return oblast;
    }

    public void setOblast(String oblast) {
        this.oblast = oblast;
    }

    public int getOcena() {
        return ocena;
    }

    public void setOcena(int ocena) {
        this.ocena = ocena;
    }

    public boolean isPolozio() {
        return polozio;
    }

    public void setPolozio(boolean polozio) {
        this.polozio = polozio;
    }

    public Predmet getPredmet() {
        return predmet;
    }

    public void setPredmet(Predmet predmet) {
        this.predmet = predmet;
    }

    @Override
    public String toString() {
        return "Stavka{" + "rbr=" + rbrStavke + ", oblast=" + oblast + ", ocena=" + ocena + '}';
    }

    @Override
    public int hashCode() {
        int hash = 7;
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
        final StavkaEvidencijeTermina other = (StavkaEvidencijeTermina) obj;
        if (this.rbrStavke != other.rbrStavke) {
            return false;
        }
        return Objects.equals(this.evidencijaTermina, other.evidencijaTermina);
    }

    @Override
    public String vratiNazivTabele() {
        return "stavkaevidencijetermina";
    }

    @Override
    public List<ApstraktniDomenskiObjekat> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktniDomenskiObjekat> lista = new ArrayList<>();
        while (rs.next()) {
            Predmet pr = new Predmet();
            pr.setIdPredmet(rs.getInt("stavkaevidencijetermina.predmet"));
            pr.setNaziv(rs.getString("predmet.naziv"));
            EvidencijaTermina et = new EvidencijaTermina();
            et.setIdEvidencijaTermina(rs.getInt("stavkaevidencijetermina.evidencijaTermina"));

            StavkaEvidencijeTermina set = new StavkaEvidencijeTermina(
                    et,
                    rs.getInt("stavkaevidencijetermina.rbrStavke"),
                    rs.getString("stavkaevidencijetermina.oblast"),
                    rs.getInt("stavkaevidencijetermina.ocena"),
                    rs.getBoolean("stavkaevidencijetermina.polozio"),
                    pr
            );
            lista.add(set);
        }
        return lista;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "evidencijaTermina, rbrStavke, oblast, ocena, polozio, predmet";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return evidencijaTermina.getIdEvidencijaTermina() + ", "
                + rbrStavke + ", "
                + "'" + oblast + "', "
                + ocena + ", "
                + (polozio ? 1 : 0) + ", "
                + predmet.getIdPredmet();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "stavkaevidencijetermina.evidencijaTermina = " + evidencijaTermina.getIdEvidencijaTermina()
                + " AND stavkaevidencijetermina.rbrStavke = " + rbrStavke;
    }

    @Override
    public ApstraktniDomenskiObjekat vratiObjekatIzRs(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "oblast = '" + oblast + "', ocena = " + ocena + ", polozio = " + (polozio ? 1 : 0) + ", predmet = " + predmet.getIdPredmet();
    }

}
