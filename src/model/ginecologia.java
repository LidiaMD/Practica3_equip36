package model;

public class ginecologia extends pacient{
private boolean esPrimerFill;
private boolean diabetesGestional;

public ginecologia(String nom, int edat, boolean alergia,  boolean esPrimerFill, boolean diabetisGestional){
  
 super(nom, edat, alergia);
 this.esPrimerFill = esPrimerFill;
 this.diabetesGestional = diabetisGestional;
 
 
}

public boolean EsPrimerFill() {
    return esPrimerFill;
}

public void setEsPrimerFill(boolean esPrimerFill) {
    this.esPrimerFill = esPrimerFill;
}

public boolean EsDiabetisGestional() {
    return diabetesGestional;
}

public void setDiabetisGestional(boolean diabetisGestional) {
    this.diabetesGestional = diabetisGestional;
}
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
   

   return (super.toString()+"Primer fill: "+ t+ "Té diabetes gestional: "+t3+ "És alèrgic: "+ t2);

}

public double grauUrgencia(){
   
    double urg=super.GrauUrgencia();
    if(esPrimerFill){
      urg += 0.3;
    }
    if(EsDiabetisGestional()){
      urg += 0.5;
    }
    
     setGrauUrgencia(urg);
    return urg;
}
public ginecologia copia(){
  return(new ginecologia(getNom(), getEdat(),isAlergia(), esPrimerFill, diabetesGestional));

}





}