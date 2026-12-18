package model;


/**
 * Pacient de cardiologia. Té en compte els minuts passats des de l'inici dels símptomes.
 */
public class cardiologia extends pacient {
    
    private int minuts;
    

    /**
     * Constructor de la classe Cardiologia
     * @param nom
     * @param edat
     * @param alergia
     * @param minuts
     */
    public cardiologia(String nom, int edat, boolean alergia, int minuts){
      super(nom, edat, alergia);
      this.minuts = minuts;

      

    }
    
    /**
     * Mètode toString de la classe Cardiologia
     * @return String amb la informació del pacient
     */
    @Override
    public String toString() {
        return (super.toString()+"Minuts: "+minuts);
    }



    /**
     * Getter de minuts
     * @return els minuts des del començament de les simptomes del pacient
     */
    public int getMinuts() {
        return minuts;
    }
    

    /**
     * Setter de minuts
     * @param minuts
     */
    public void setMinuts(int minuts) {
        this.minuts = minuts;
    }

    /**
     * Mètode grauUrgencia de la classe Cardiologia
     * @return grau d'urgència del pacient
     */
    @Override
    public double grauUrgencia(){
        double urg =super.grauUrgencia()+((minuts/5) * 0.1);
        setGrauUrgencia(urg);
        return (urg);
    }
    /**
     * Mètode copia de la classe Cardiologia
     * @return copia de l'objecte Cardiologia
     */
    public cardiologia copia(){
        cardiologia c = new cardiologia(getNom(), getEdat(),isAlergia(), minuts);
        c.setCodi(this.getCodi());
        comptador--;
        c.setGrauUrgencia(this.getGrauUrgencia());
        return c;
    }

}

