package llista;

import model.pacient;

public class LlistaPacients{
    // Classe llista pacienta. Es defineix la llista on es guarden cadascun dels pacients.
    private pacient[] llista;
    private int numPacients;

    public LlistaPacients(int mida){
        llista = new pacient[mida];
        numPacients=0;
    }

    public void afegirPacient(pacient pac){
        //falta fer còpia a pac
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

    public void getPacientsSala(){
        //s'ha de fer com a mètode toString
        for (int i=0; i<numPacients; i++){
            System.out.println(llista[i]);
        }
        
    }


}
