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
           llista[i].GrauUrgencia();
        }
    }
    
    public void incrementarUrgencia(double punts){ //e
        for(int i=0; i<numPacients; i++){
            llista[i].incrementarUrgencia(punts);
        }
    }

    public String toString(){
        
        String text = "";
        if(numPacients!=0){
            
         for (int i=0; i<numPacients; i++){
            text = text + llista[i].toString() + "\n";
         }
        }
        else{
            text = "No hi ha pacients a la llista";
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
                if(llista[i].GrauUrgencia()> max){
                    max = llista[i].GrauUrgencia();
                }
            }
          }
          if(e.equalsIgnoreCase("cardiologia")){

            for(int i= 0; i< numPacients; i++){
                if(llista[i].GrauUrgencia()> max){
                    max = llista[i].GrauUrgencia();
                    
                }
            }
          }
            if(e.equalsIgnoreCase("traumatologia")){
    
                for(int i= 0; i< numPacients; i++){
                    if(llista[i].GrauUrgencia()> max){
                        max = llista[i].GrauUrgencia();
                    }
                }
            }
            if(e.equalsIgnoreCase("altres")){
    
                for(int i= 0; i< numPacients; i++){
                    if(llista[i].GrauUrgencia()> max){
                        max = llista[i].GrauUrgencia();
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

     public int getNumPacients() {
         return numPacients;
     }

     

     

}

