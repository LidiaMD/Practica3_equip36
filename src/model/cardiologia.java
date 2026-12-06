package model;

public class cardiologia extends pacient {
    
    private int minuts;

    public cardiologia(String nom, int edat, boolean alergia, int minuts){
      super(nom, edat, alergia);
      this.minuts = minuts;

      

    }

    @Override
    public String toString() {
        return "cardiologia [minuts=" + minuts + ", getMinuts()=" + getMinuts() + ", getNom()=" + getNom()
                + ", getEdat()=" + getEdat() + ", isAlergia()=" + isAlergia() + ", toString()=" + super.toString()
                + "]";
    }




    public int getMinuts() {
        return minuts;
    }

    public void setMinuts(int minuts) {
        this.minuts = minuts;
    }

    public double grauUrgencia(){
        double urg =super.GrauUrgencia()+((minuts/5) * 0.1);
        setGrauUrgencia(urg);
        return (urg);
    }
    public cardiologia copia(){
        return(new cardiologia(getNom(), getEdat(),isAlergia(), minuts));
    }

}

