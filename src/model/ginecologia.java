package model;

public class ginecologia extends pacient{
private boolean esPrimerFill;
private boolean diabetesGestional;

public ginecologia(String nom, int edat, boolean esPrimerFill, boolean diabetesGestional, boolean alergia){
  
 super(nom, edat);
 this.esPrimerFill = esPrimerFill;
 this.diabetesGestional = diabetesGestional;
 this.setAlergia(alergia);
 
 
}

public boolean EsPrimerFill() {
    return esPrimerFill;
}

public void setEsPrimerFill(boolean esPrimerFill) {
    this.esPrimerFill = esPrimerFill;
}

public boolean EsDiabetesGestional() {
    return diabetesGestional;
}

public void setDiabetesGestional(boolean diabetesGestional) {
    this.diabetesGestional = diabetesGestional;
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

   if(EsDiabetesGestional()){
     t3 = "si";

   }
   else{
     t3 = "No";
   }
   

   return (super.toString()+"Primer fill: "+ t+ "Té diabetes gestional: "+t3+ "És alèrgic: "+ t2);

}

public double grauUrgencia(){
   
    double urg=super.grauUrgencia();
    if(esPrimerFill){
      urg += 0.3;
    }
    if(EsDiabetesGestional()){
      urg += 0.5;
    }


    return urg;
}







}