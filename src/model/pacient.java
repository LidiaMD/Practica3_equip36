package model;
import java.io.Serializable;

public class pacient implements Serializable {
private String nom;
private int edat;
private boolean alergia;
private double grauUrgencia;
private static int comptador = 1;
private int codi;

public pacient(String nom, int edat, boolean alergia){
//modificar constructor segons el tipus de malaltia
 this.nom = nom;
 this.edat = edat;
 this.alergia = alergia;
 this.codi = comptador;
 comptador++;

 //codi
 
}

public int getCodi() {
    return codi;
}


public void setCodi(int codi) {
    this.codi = codi;
}

public String getNom() {
    return nom;
}

public int getEdat() {
    return edat;
}



public boolean isAlergia() {
    return alergia;
}

public void setAlergia(boolean alergia) {
    this.alergia = alergia;
}


public double grauUrgencia(){
   //getter i setter 
    grauUrgencia=(edat/20.0);
    return grauUrgencia;
}

@Override
public String toString() {
    return "pacient [nom=" + nom + ", edat=" + edat + ", alergia=" + alergia + ", grauUrgencia=" + grauUrgencia
            + ", codi=" + codi + "]";
}

public double incrementarUrgencia(double punts){
    grauUrgencia=grauUrgencia+punts;
    return grauUrgencia;
}
public pacient copia(){

    pacient c = new pacient(this.nom, this.edat, this.alergia);
    c.setCodi(this.codi);
    c.setGrauUrgencia(this.grauUrgencia);

    return c;
}

public void setGrauUrgencia(double grauUrgencia) {
    this.grauUrgencia = grauUrgencia;
}

public double getGrauUrgencia() {
    return grauUrgencia;
}



}