package model;

public class traumatologia extends pacient{
private String zonaLesio;


public traumatologia(String nom, int edat, boolean alergia, String zonaLesio ){
 super(nom, edat, alergia);
 this.zonaLesio = zonaLesio;
    
}


public String getZonaLesio() {
  return zonaLesio;
}


public void setZonaLesio(String zonaLesio) {
  this.zonaLesio = zonaLesio;
}


@Override
public String toString() {
  return (super.toString()+"traumatologia [zonaLesio=" + zonaLesio + "]");
}
public traumatologia copia(){
  return(new traumatologia(getNom(), getEdat(),isAlergia(), zonaLesio));

}
   

   
   
}
