package model;


/**
 * Pacient d'altres especialitats. Guarda una breu explicació del cas.
 */
public class altres extends pacient{
private String explicacio;


/**
 * Constructor de la classe Altres
 * @param nom
 * @param edat
 * @param alergia
 * @param e
 */
public altres(String nom, int edat, boolean alergia, String e ){
 super(nom, edat, alergia);

 explicacio = e;


}

/**
 * Getter de l'explicació
 * @return una explicacio de l'estat del pacient
 */
public String getExplicacio() {
    return explicacio;
}


/**
 * Setter de l'explicació
 * @param explicacio 
 */
public void setExplicacio(String explicacio) {
    this.explicacio = explicacio;
}

/**
 * Mètode toString de la classe Altres
 */
@Override
public String toString() {
    return (super.toString()+"Explicació: "+explicacio);
}

/**
 * Mètode copia de la classe Altres
 * @return copia de l'objecte Altres
 */
public altres copia(){
  altres a = new altres(getNom(), getEdat(),isAlergia(), explicacio);
  a.setCodi(this.getCodi());
  comptador--;
  a.setGrauUrgencia(this.getGrauUrgencia());
  return a;
  
}



}
