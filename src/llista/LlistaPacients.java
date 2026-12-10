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

    public LlistaPacients(int mida){
        llista = new pacient[mida];
        numPacients=0;
    }

    public void afegirPacient(pacient pac)throws LlistaPacientsException{
        //falta fer còpia a pac
        if(numPacients >= llista.length){
            throw new LlistaPacientsException("Atenció: No es poden afegir més pacients, s'ha arribat al límit de la llista.");
        }
        llista[numPacients]= pac.copia();
        numPacients++;
    }

    public void assignarGrauUrgencia(){
        for(int i=0; i<numPacients; i++){
           llista[i].grauUrgencia();
        }
    }
    
    public void incrementarUrgencia(double punts){ //e
        for(int i=0; i<numPacients; i++){
            llista[i].incrementarUrgencia(punts);
        }
    }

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
    /*3. Consultes 1, 2 i 3 a LlistaPacients : 1) 
    Quants pacients tinc d'una certa especialitat 
    (indicada per paràmetre)? (retorna int). */
    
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
     public int QuantsPacientsAlergia(){
        int n =0;
        for(int i=0; i< numPacients; i++){
            if(llista[i].isAlergia()){
                n++;
            }
        }
        return n;
     }

     public pacient pacMesUrgent(){
        double max=0.0;
        pacient pac=null;
        int posicio=0;
        for(int i=0; i<numPacients; i++){
            if(numPacients==0){
                return null;
            }
            if(llista[i].grauUrgencia() > max){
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

     public void guardarEnFitxer(String nomFitxer) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFitxer))) {
            oos.writeObject(this);
        }
    }

    public static LlistaPacients carregarDeFitxer(String nomFitxer) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomFitxer))) {
            return (LlistaPacients) ois.readObject();
        }
    }

    public void guardarSala(String nomFitxer) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomFitxer))) {
            oos.writeObject(this);
        }
    }

    public static LlistaPacients carregarSala(String nomFitxer) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(nomFitxer))) {
            return (LlistaPacients) ois.readObject();
        }
    }

    public int getNumPacients() {
        return numPacients;
    }
    

}

