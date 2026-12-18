package model;
import java.io.Serializable;


/**
 * Classe base que representa un pacient d'urgències, amb les seves dades comunes, codi i grau d'urgència.
 */
public class pacient implements Serializable {
private String nom;
private int edat;
private boolean alergia;
private double grauUrgencia;
protected  static int comptador = 1;
private int codi;
 

/**
 * Constructor de la classe Pacient
 * @param nom
 * @param edat
 * @param alergia
 */
public pacient(String nom, int edat, boolean alergia){
//modificar constructor segons el tipus de malaltia
 this.nom = nom;
 this.edat = edat;
 this.alergia = alergia;
 this.codi = comptador;
 comptador++;

 //codi
 
}
/**
 * Getter de codi
 * @return codi del pacient
 */
public int getCodi() {
    return codi;
}

/**
 * Setter de codi
 * @param codi codi del pacient
 */
public void setCodi(int codi) {
    this.codi = codi;
}

/**
 * Getter de nom
 * @return nom del pacient
 */
public String getNom() {
    return nom;
}


/**
 * Getter de edat
 * @return edat
 */
public int getEdat() {
    return edat;
}


/**
 * Getter de alergia
 * @return si el pacient té alergia o no
 */
public boolean isAlergia() {
    return alergia;
}

/**
 * Setter de alergia 
 * @param alergia 
 */
public void setAlergia(boolean alergia) {
    this.alergia = alergia;
}

/**
 * Mètode grauUrgencia de la classe Pacient
 * @return grau d'urgència del pacient
 */
public double grauUrgencia(){
   //getter i setter 
    grauUrgencia=(edat/20.0);
    return grauUrgencia;
}


/**
 * Mètode toString de la classe Pacient
 */
@Override
public String toString() {
    return "pacient [nom=" + nom + ", edat=" + edat + ", alergia=" + alergia + ", grauUrgencia=" + grauUrgencia
            + ", codi=" + codi + "]";
}

/**
 * Mètode incrementarUrgencia de la classe Pacient
 * @param punts
 * @return grau d'urgencia
 */
public double incrementarUrgencia(double punts){
    grauUrgencia=grauUrgencia+punts;
    return grauUrgencia;
}

/**
 * Mètode copia de la classe Pacient
 * @return copia del pacient
 */
public pacient copia(){

    pacient c = new pacient(this.nom, this.edat, this.alergia);
    c.setCodi(this.codi);
    c.setGrauUrgencia(this.grauUrgencia);

    return c;
}

/**
 * Setter de grauUrgencia
 * @param grauUrgencia 
 */
public void setGrauUrgencia(double grauUrgencia) {
    this.grauUrgencia = grauUrgencia;
}

/**
 * Getter de grauUrgencia
 * @return grau urgencia 
 */
public double getGrauUrgencia() {
    return grauUrgencia;
}



}