package model;


/**
 * Pacient de traumatologia. Guarda la zona del cos lesionada.
 */
public class traumatologia extends pacient{
private String zonaLesio;


/**
 * Constructor de la classe Traumatologia
 * @param nom 
 * @param edat
 * @param alergia
 * @param zonaLesio
 */
public traumatologia(String nom, int edat, boolean alergia, String zonaLesio ){
 super(nom, edat, alergia);
 this.zonaLesio = zonaLesio;
    
}

/**
 * Getter de la zona de la lesió
 * @return la zona lesionada
 */
public String getZonaLesio() {
  return zonaLesio;
}

/**
 * Setter de la zona de la lesió
 * @param zonaLesio
 */
public void setZonaLesio(String zonaLesio) {
  this.zonaLesio = zonaLesio;
}

/**
 * Mètode toString de la classe Traumatologia
 * @return to String de la classe Traumatologia
 */
@Override
public String toString() {
  return (super.toString()+"traumatologia [zonaLesio=" + zonaLesio + "]");
}
/**
 * Mètode copia de la classe Traumatologia
 * @return
 */
public traumatologia copia(){
  traumatologia t = new traumatologia(getNom(), getEdat(),isAlergia(), zonaLesio);
  t.setCodi(this.getCodi());
  comptador--;
  t.setGrauUrgencia(this.getGrauUrgencia());
  return t;
 

}
   

   
   
}
