package model;



/**
 * Pacient de ginecologia. Té en compte si és el primer fill i si té diabetis gestacional.
 */
public class ginecologia extends pacient{
private boolean esPrimerFill;
private boolean diabetesGestional;

/**
 * Constructor de la classe Ginecologia
 * @param nom
 * @param edat
 * @param alergia
 * @param esPrimerFill
 * @param diabetesGestional
 */
public ginecologia(String nom, int edat, boolean alergia,  boolean esPrimerFill, boolean diabetisGestional){
  
 super(nom, edat, alergia);
 this.esPrimerFill = esPrimerFill;
 this.diabetesGestional = diabetisGestional;
 
 
}

/**
 * Getter de esPrimerFill
 * @return  true si és primer fill i false en cas contrari
 */
public boolean EsPrimerFill() {
    return esPrimerFill;
}

/**
 * Setter de esPrimerFill
 * @param esPrimerFill
 */
public void setEsPrimerFill(boolean esPrimerFill) {
    this.esPrimerFill = esPrimerFill;
}
/**
 * Getter de diabetesGestional
 * @return true si té diabetis i false si no
 */
public boolean EsDiabetisGestional() {
    return diabetesGestional;
}
/**
 * Setter de diabetesGestional
 * @param diabetisGestional
 */
public void setDiabetisGestional(boolean diabetisGestional) {
    this.diabetesGestional = diabetisGestional;
}

/**
 * Mètode toString de la classe Ginecologia
 */
public String toString(){
   String t2;
   String t3;
   String t;

   if(esPrimerFill){
    t = "si";
   }
   else{
    t = "No";
   }

   if(super.isAlergia()){
     t2 = "si";

   }
   else{
     t2 = "No";
   }

   if(EsDiabetisGestional()){
     t3 = "si";

   }
   else{
     t3 = "No";
   }
   

   return (super.toString()+"Primer fill: "+t+" Diabetis gestional: "+t3+" Alergia: "+t2);

}
/**
 * Mètode grauUrgencia de la classe Ginecologia
 * @return grau d'urgència del pacient
 */
@Override
public double grauUrgencia(){
   
    double urg=super.grauUrgencia();
    if(esPrimerFill){
      urg += 0.3;
    }
    if(EsDiabetisGestional()){
      urg += 0.5;
    }
    setGrauUrgencia(urg);

    return urg;
}
/**
 * Mètode copia de la classe Ginecologia
 * @return copia de l'objecte Ginecologia
 */
public ginecologia copia(){
  ginecologia g = new ginecologia(getNom(), getEdat(),isAlergia(), esPrimerFill, diabetesGestional);
  g.setCodi(this.getCodi());
  comptador--;
  g.setGrauUrgencia(this.getGrauUrgencia());
  return g;

}





}