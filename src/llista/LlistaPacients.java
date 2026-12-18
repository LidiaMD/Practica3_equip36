package llista;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import model.*;

public class LlistaPacients implements Serializable{
    // Classe llista pacienta. Es defineix la llista on es guarden cadascun dels pacients.
    private pacient[] llista;
    private int numPacients;

    /**
     * Constructor de la llista de pacients
     * @param mida   el nombre max de pacients
     */
    public LlistaPacients(int mida){
        llista = new pacient[mida];
        numPacients=0;
    }

    /**
     * Mètode per afegir pacients a la llista
     * @param pac
     * @throws LlistaPacientsException
     */
    public void afegirPacient(pacient pac)throws LlistaPacientsException{
        //falta fer còpia a pac
        if(numPacients >= llista.length){
            throw new LlistaPacientsException("Atenció: No es poden afegir més pacients, s'ha arribat al límit de la llista.");
        }
        llista[numPacients]= pac.copia();
        numPacients++;
    }

    /**
     * Mètode que assigna el grau d'urgència als pacients
     */
    public void assignarGrauUrgencia(){
        for(int i=0; i<numPacients; i++){
           llista[i].grauUrgencia();
        }
    }
    
    /**
     * Mètode que permet incrementar l'urgència de tots els pacients alhora
     * @param punts
     */
    public void incrementarUrgencia(double punts){ //e
        for(int i=0; i<numPacients; i++){
            llista[i].incrementarUrgencia(punts);
        }
    }

    /**    (non-Javadoc)
     * Mètode toString
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        if (numPacients == 0) {
            return "No hi ha cap pacient a la sala";
        }

        String text = "";
        for (int i = 0; i < numPacients; i++) {
            text += llista[i].toString() + "\n";
        }
        return text;
    }
   

    /**
     * Mètode que retorna la quantitat de pacients que hi ha d'una especialitat en concret
     * @param e nom d'especialitat
     * @return nombre de pacients que hi ha a l'especialitat
     */
    public int QuantsPacientsEspecialitat(String e){
        int num = 0;

        if(e.equalsIgnoreCase("ginecologia")){
        for(int i= 0; i< numPacients; i++){
            if(llista[i] instanceof model.ginecologia){
                num++;
            }
        }
        }
        else if(e.equalsIgnoreCase("cardiologia")){

        for(int i= 0; i< numPacients; i++){
            if(llista[i] instanceof model.cardiologia){
                num++;
            }
        }
        }
        else if(e.equalsIgnoreCase("traumatologia")){

            for(int i= 0; i< numPacients; i++){
                if(llista[i] instanceof model.traumatologia){
                    num++;
                }
            }
        }
        else if(e.equalsIgnoreCase("altres")){

            for(int i= 0; i< numPacients; i++){
                if(llista[i] instanceof model.altres){
                    num++;
                }
            }
        }
        else{
            num = -1;
        }
    
        return num;
    }


    /**
     * Mètode que retorna el grau més urgent d'una especialitat
     * @param e és el nom de l'especialitat
     * @return retorna el grau més gran
     */
    public double GrauMesUrg(String e){
        double max = 0.0;

        if(e.equalsIgnoreCase("ginecologia")){
        for(int i= 0; i< numPacients; i++){
            if(llista[i] instanceof model.ginecologia){
                if(llista[i].getGrauUrgencia()> max){
                    max = llista[i].getGrauUrgencia();
                }
            }
        }
        }
        if(e.equalsIgnoreCase("cardiologia")){
        
        for(int i= 0; i< numPacients; i++){
            if(llista[i] instanceof model.cardiologia){
                if(llista[i].getGrauUrgencia()> max){
                    max = llista[i].getGrauUrgencia();
                }
            }
        }
        }
        if(e.equalsIgnoreCase("traumatologia")){

            for(int i= 0; i< numPacients; i++){
                if(llista[i] instanceof model.traumatologia){
                    if(llista[i].getGrauUrgencia()> max){
                        max = llista[i].getGrauUrgencia();
                    }
                }
                
            }
        }
        if(e.equalsIgnoreCase("altres")){

            for(int i= 0; i< numPacients; i++){
                if(llista[i] instanceof model.altres){
                    if(llista[i].getGrauUrgencia()> max){
                        max = llista[i].getGrauUrgencia();
                    }
                }
                
            }
        }
    
        return max;
    }

    /**
     * Mètode que calcula quants pacients amb al·lèrgies hi ha
     * @return nombre de pacients amb al·lèrgies
     */
    public int QuantsPacientsAlergia(){
        int n =0;
        for(int i=0; i< numPacients; i++){
            if(llista[i].isAlergia()){
                n++;
            }
        }
        return n;
    }

    /**
     * Mètode que calcula quin és el pacient més urgent de la llista i el retira
     * @return el pacient més urgent de la llista
     */
    public pacient pacMesUrgent(){
        if (numPacients == 0) return null;
        double max = -1.0; 
        pacient pac=null;
        int posicio=0;
        for(int i=0; i<numPacients; i++){
            if(numPacients==0){
                return null;
            }
            if(llista[i].getGrauUrgencia() > max){
                max = llista[i].getGrauUrgencia();
                pac=llista[i];
                posicio=i;
            }
        }
        for (int j= posicio; j<numPacients-1; j++){
            llista[j]=llista[j+1];
        }
        llista[numPacients-1]=null;
        numPacients--;
        return pac;
    }

    /**
     * Mètode que calcula el nombre de pacients que tenen diabetis gestacional
     * @return nombre de pacients amb diabetis gestacional
     */
    public int quantsDiabetisGestacional(){
        int diab=0;
        for(int i=0; i<numPacients; i++){
            if(llista[i] instanceof ginecologia){
                ginecologia gin = (ginecologia) llista[i];
                    if (gin.EsDiabetisGestional()) {
                    diab++;
                    }
            }
        }
        return diab;
    }

    /**
     * Mètode que serveix per obtenir el nombre de pacients de cardiologia als que han començat els síntomes abans de certs minuts
     * @param min nombre de minuts posteriors a l'inici de símptomes
     * @return nombre de pacients
     */
    public int cardioXmin(int min){
        int minuts =0;
        for (int i=0; i<numPacients; i++){
            if(llista[i] instanceof cardiologia){
                cardiologia cardio = (cardiologia) llista[i];
                if(cardio.getMinuts() > min){
                    minuts++;
                }

            }
        }
        return minuts;
        }


    /**
     * Mètode que guarda la sala en un fitxer
     * @param nomFitxer
     * @throws IOException
     */
    public void guardarSala(String nomFitxer) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFitxer))) {
            oos.writeObject(this);
        }
    }

    /**
     * Carrega la informació de la sala a partir d'un fitxer
     * @param nomFitxer
     * @return l'objecte carregat des del fitxer
     * @throws IOException
     * @throws ClassNotFoundException
     */
    public static LlistaPacients carregarSala(String nomFitxer) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomFitxer))) {
            return (LlistaPacients) ois.readObject();
        }
    }

    /**
     * Getter de nombre de pacients total de la llista
     * @return nombre de pacients total de la llista
     */
    public int getNumPacients() {
        return numPacients;
    }
    

}

