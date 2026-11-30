package model;

public class ginecologia extends pacient{
private boolean esPrimerFill;
private boolean diabetesGestional;

public ginecologia(String nom, int edat){
  
 super(nom, edat);
 esPrimerFill = false;
 diabetesGestional = false;
 
 
}

public boolean EsPrimerFill() {
    return esPrimerFill;
}

public void setEsPrimerFill(boolean esPrimerFill) {
    this.esPrimerFill = esPrimerFill;
}

public boolean isDiabetesGestional() {
    return diabetesGestional;
}

public void setDiabetesGestional(boolean diabetesGestional) {
    this.diabetesGestional = diabetesGestional;
}
public String toString(){
   String t;
   String t2;
   String t3;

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

   if(isDiabetesGestional()){
     t3 = "si";

   }
   else{
     t3 = "No";
   }
   

   return (super.toString()+"Primer fill: "+ t+ "Té diabetes gestional: "+t3);

}

public double grauUrgencia(){
   
    double urg=super.grauUrgencia();
    if(esPrimerFill){
      urg = urg +0.3;
    }
    if(isDiabetesGestional()){
      urg = urg +0.5;
    }


    return urg;
}







}