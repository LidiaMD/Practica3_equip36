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

    public void getPacientsSala(){
        //s'ha de fer com a mètode toString
        if(numPacients==0){
            System.out.println("No hi ha cap pacient a la sala d'espera.");
        }
        else {
         for (int i=0; i<numPacients; i++){
            System.out.println(llista[i]);
        }

        }
      
        
    }
    /*3. Consultes 1, 2 i 3 a LlistaPacients : 1) 
    Quants pacients tinc d'una certa especialitat 
    (indicada per paràmetre)? (retorna int). */
    /* 
     public int QuantsPacientsEspecialitat(){
          int num = 0;
          for(int i=0; i<numPacients; i++){
            if()
          }

     }*/

}
