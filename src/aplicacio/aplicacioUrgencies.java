package aplicacio;


import java.util.Scanner;

import llista.LlistaPacients;
import llista.LlistaPacientsException;
import model.*;
import java.io.*;

public class aplicacioUrgencies{
    static Scanner teclat = new Scanner(System.in);
    public static void main(String[] args) {

        /**
         * Creació de la llista
         */
       LlistaPacients llistaPac = new LlistaPacients(30);
       String fitxerSala = "sala_espera.ser";

       try {
            llistaPac = LlistaPacients.carregarSala(fitxerSala);
            System.out.println("Sala carregada correctament des de " + fitxerSala);
        } 
        catch (Exception e) { 
             System.out.println("No s'ha trobat cap fitxer previ. S'ha creat una sala nova.");
        }

        // Classe main. Aqui serà on s'entrin les dades per poder executrar el programa.

        //utilitzem el menú
        int numero = 0;
        mostraMenu();
        boolean CaseCorrecte = false;
        

        /**
         * Si no hi ha cap error anterior permet començar a utilitzar el menú
         */
        while(!CaseCorrecte){
            try{
            numero=Integer.parseInt(teclat.nextLine());
            if((numero> 13)||(numero<1)){
                throw new LlistaPacientsException("Les opcions van de 1 a 13. Intenta-ho de nou:");
            }
            else{
                CaseCorrecte = true;
            }
        
            }catch(NumberFormatException e){
            System.out.println("Introdueix un nombre valid.\n");
            }
            catch (LlistaPacientsException e){
                System.out.println(e.getMessage());
            }
        }

        /**
         * Cadascun dels casos del menú
         */
        while (numero !=13){
            switch(numero){
                case 1:
                    /**
                     * afegeix dades d'un pacient a la llista
                     */
                    String nom = "";
                    int edat=0;
                    String alergia= "";
                    boolean alergiaBoolea = false;
                    int especialitat= 0;
                    boolean EdatCorrecta = false;
                    pacient p = null;

                    System.out.println("Digues les dades del nou pacient\\n");
                    System.out.println("Com es diu?\n"); 
                    nom=teclat.nextLine();
                    System.out.println("Quants anys te?\n");//No pot ser negatiu, caracter superior a 120, nombre no enter , etc...
                    
                    while(!EdatCorrecta){
                    try{
                     edat=Integer.parseInt(teclat.nextLine());

                    if((edat>120)||(edat<0)){
                     throw new LlistaPacientsException("Introdueix una edat vàlida!");
                    }
                    EdatCorrecta = true;
                    }
                    catch(NumberFormatException e){
                        System.out.println("Introdueix un numero valid.");
                    }
                    catch(LlistaPacientsException e){
                        System.out.println(e.getMessage());
                    }
                   }
                    
                    
                    System.out.println("Té al·lèrgies? ");

                    boolean AlergiaCorrecte = false;
                    while(!AlergiaCorrecte){
                    try{
                         alergia=teclat.nextLine();
                         if((alergia.equalsIgnoreCase("true"))||(alergia.equalsIgnoreCase("Sí"))){
                            alergiaBoolea = true;
                            AlergiaCorrecte = true;
                         }
                         else if((alergia.equalsIgnoreCase("false"))||(alergia.equalsIgnoreCase("No"))){
                            alergiaBoolea = false;
                            AlergiaCorrecte = true;
                         }
                         else{
                            throw new LlistaPacientsException("Introdueix (true/false) o (Sí/No)");
                         }
                        
                    }
                    catch(NumberFormatException e){
                        System.out.println("Introdueix un valor vàlid (true/false) o (Sí/No).");
                    }
                    catch(LlistaPacientsException e){
                        System.out.println(e.getMessage());
                      
                    }
                }
                    System.out.println("Quina és l'especialitat?\n"
                                      + "1 per a ginecologia.\n"
                                      + "2 per a cardiologia.\n"
                                      + "3 per a traumatologia.\n"
                                      + "4 per a altres");
                    
                    
                    boolean especialitatCorrecta = false;
                    while(!especialitatCorrecta){
                     
                    try{

                    especialitat= Integer.parseInt(teclat.nextLine());
                        if((especialitat >4)||(especialitat <1)){
                           throw new LlistaPacientsException("Tria un numero entre 1 i 4. Intenta-ho de nou:");
                        }else{
                        especialitatCorrecta = true;
                        }
                    }
                    catch(LlistaPacientsException e){
                        System.out.println(e.getMessage());
                    }
                    catch(NumberFormatException e){
                        System.out.println("Introdueix un numero valid.");
                    }

                    }  
                    
                    switch(especialitat){
                        case 1:
                            //pregunta primer fill
                            System.out.println("Es el primer fill? (true/false) o (Sí/No)");
            
                            boolean esPrimerFill = false;
                            String Fill;
                            // fer servir la mateixa logica que alergia
                            boolean PrimerFillCorrecte = false;
                    while(!PrimerFillCorrecte){
                    try{
                         Fill=teclat.nextLine();
                         if(Fill.equalsIgnoreCase("true") || Fill.equalsIgnoreCase("Sí")){
                            esPrimerFill = true;
                            PrimerFillCorrecte = true;
                         }
                         else if(Fill.equalsIgnoreCase("false") || Fill.equalsIgnoreCase("No")){
                            esPrimerFill = false;
                            PrimerFillCorrecte = true;
                         }
                         else{
                            throw new LlistaPacientsException("Introdueix (true/false) o (Sí/No)");
                         }
                        
                     
                        }
                        catch(NumberFormatException e){
                        System.out.println("Introdueix un valor vàlid (true/false) o (Sí/No).");
                        }
                        catch(LlistaPacientsException e){
                        System.out.println(e.getMessage());
                      
                         }
                        }
                    
        

                            //pregunta diabetis
                            System.out.println("Té diabetis? (true/false) o (Sí/No)");

                            boolean diabetisGestional = false;
                            String diabetis;
                            boolean DiabetisCorrecte = false;
                    while(!DiabetisCorrecte){
                    try{
                         diabetis=teclat.nextLine();
                         if(diabetis.equalsIgnoreCase("true") || diabetis.equalsIgnoreCase("Sí")){
                            diabetisGestional = true;
                            DiabetisCorrecte = true;
                         }
                         else if(diabetis.equalsIgnoreCase("false") || diabetis.equalsIgnoreCase("No")){
                            diabetisGestional = false;
                            DiabetisCorrecte = true;
                         }
                         else{
                            throw new LlistaPacientsException("Introdueix (true/false) o (Sí/No)");
                         }
                        }
                         catch(NumberFormatException e){
                          System.out.println("Introdueix un valor vàlid (true/false) o (Sí/No).");
                         }catch(LlistaPacientsException e){
                           System.out.println(e.getMessage());
                         }
                        }

                            //decidir si setters o posat a capçalera
                            p = new ginecologia(nom, edat, alergiaBoolea, esPrimerFill, diabetisGestional);
                            break;
                        case 2:
   
                            
                            System.out.println("Quants minuts han passat des de l'inici de les simptomes?\n");
                            boolean minutsCorrectes = false;
                            int m = 0;
                            while(!minutsCorrectes){
                            try{
                              m = Integer.parseInt(teclat.nextLine());
                              if( m < 0){
                                throw new LlistaPacientsException("Introdueix un numero vÀlid");
                              }
                              else{
                                minutsCorrectes = true;
                              }
                              
                            }
                            catch(NumberFormatException e){
                                System.out.println("Introdueix un numero valid.");
                            }
                            catch(LlistaPacientsException  e){
                                System.out.println(e.getMessage());
                            }
                            }
                            p = new cardiologia(nom, edat, alergiaBoolea, m);
                            break;
                        case 3:

                            System.out.println("En quina zona del cos té la lesió?\n");
                            String zonaLesionada = teclat.nextLine();
                            p = new traumatologia(nom, edat, alergiaBoolea, zonaLesionada);
                            break;
                        case 4:

                           System.out.println("Anoti una breu explicació.\n");
                           String explicacio = teclat.nextLine();
                           p = new altres(nom, edat, alergiaBoolea, explicacio);
                           break;
                    }       
                    
                  
                
                   if(p != null){
                    try{
                    llistaPac.afegirPacient(p);
                    }
                     catch(LlistaPacientsException e){
                    System.out.println(e.getMessage());
                     }
                   }
                    
                    break;
                
                    
                case 2:
                    /**
                     * Assigna el grau d'urgència corresponent a cada pacient
                     */
                    if(llistaPac.getNumPacients()==0){
                        System.out.println("No hi ha cap pacient a la sala");
                    }
                    else{
                        llistaPac.assignarGrauUrgencia();
                        System.out.println("Graus d'urgència assignats.\n");
                    }
                    break;

                case 3: 
                   /**
                    * Incrementa el grau d'urgència de tots els pacients
                    */
                   if(llistaPac.getNumPacients()==0){
                        System.out.println("No hi ha cap pacient a la sala");
                    }
                    else{
                        double grau = 0.0;
                        System.out.println("Quin és el grau d'urgència que vols incrementar");
                        boolean grauCorrecte = false;

                        while(!grauCorrecte){
                            try{
                                grau= Double.parseDouble(teclat.nextLine());
                                if(grau < 0){
                                    throw new LlistaPacientsException("Introdueix un numero valid.");
                                }
                                else{
                                    grauCorrecte = true;
                                }
                            }
                            catch(NumberFormatException e){
                                System.out.println("Introdueix un numero valid.");
                            }
                            catch(LlistaPacientsException e){
                                System.out.println(e.getMessage());
                            }
                        }
                        if(llistaPac.getNumPacients()==0){
                            System.out.println("No hi ha cap pacient a la sala");
                        }
                        else{
                            llistaPac.incrementarUrgencia(grau);
                        }
                    }
                    break;
                case 4:
                    /**
                     * Aten el pacient més urgent
                     */
                    pacient pacAtes = llistaPac.pacMesUrgent();
                    if (pacAtes != null) {
                        System.out.println("El pacient " + pacAtes + " ha sigut atès");
                        try (BufferedWriter escriptura = new BufferedWriter(new FileWriter("pacients_atesos.txt", true))) {
                            escriptura.write(pacAtes.toString());
                            escriptura.newLine();
                        } 
                        catch (IOException e) {
                            System.out.println("Error en escriure al fitxer: " + e.getMessage());
                        }
                    } else {
                        System.out.println("No hi ha cap pacient pendent d'atendre.");
                    }
                    break;
                case 5: 
                    /**
                     * Guarda sala en document
                     */
                    String fitxer = "sala_espera.ser";
                    boolean corr=false;
                    int opcioSer=0;
                    System.out.println("1. Guardar sala a " + fitxer);
                    System.out.println("2. Carregar sala des de " + fitxer);
                    while(!corr){
                        try{
                            opcioSer = Integer.parseInt(teclat.nextLine());
                            if(opcioSer<=0 || opcioSer>2){
                                throw new LlistaPacientsException("Introdueix un nombre vàlid");
                            }
                            else{corr=true;}
                        }
                        catch(NumberFormatException e){
                            System.out.println("Introdueix un numero valid.");
                        }
                        catch(LlistaPacientsException e){
                            System.out.println(e.getMessage());
                        }
                    }
                     if (opcioSer == 1) {
                        try {
                            llistaPac.guardarSala(fitxer);
                            System.out.println("Sala guardada correctament a " + fitxer);
                        } 
                        catch (IOException e) {
                            System.out.println("Error d'E/S en guardar la sala: " + e.getMessage());
                        }
                    }  
                    else if (opcioSer == 2) {
                        try {
                            llistaPac = LlistaPacients.carregarSala(fitxer);
                            System.out.println("Sala carregada correctament des de " + fitxer);
                        }  
                        catch (IOException e) {
                            System.out.println("Error d'E/S en carregar la sala: " + e.getMessage());
                        } 
                        catch (ClassNotFoundException e) {
                            System.out.println("Error: no s'ha trobat la classe en deserialitzar: " + e.getMessage());
                        }
                    } 
                    else {
                        System.out.println("Opció no vàlida.");
                    }
                     break;
                case 6:
                    /**
                     * Carregar dades des de fitxer
                     */
                    try {
                       java.io.File arxiu = new java.io.File("Exemple.csv");
                        Scanner lector = new Scanner(arxiu);

                        while(lector.hasNextLine()){
                            String linia = lector.nextLine();
                            String dades[] = linia.split(";");

                            //ginecologia, Maria Lopez, 30, false, true, false
                            String tipusEspecialitat = dades[0];
                            String nomPacient = dades[1];
                            int edatPacient = Integer.parseInt(dades[2]);
                            boolean alergiaPacient = Boolean.parseBoolean(dades[3]);
                            boolean primerFillPacient;
                            boolean diabetisPacient;
                            int minutsPacient;
                            String zonaPacient;
                            String explicacioPacient;

                            //(String nom, int edat, boolean alergia,  boolean esPrimerFill, boolean diabetisGestional)
                            if(tipusEspecialitat.equalsIgnoreCase("ginecologia")){
                                primerFillPacient = Boolean.parseBoolean(dades[4]);
                                diabetisPacient = Boolean.parseBoolean(dades[5]);
                                llistaPac.afegirPacient(new ginecologia(nomPacient, edatPacient, alergiaPacient, primerFillPacient, diabetisPacient));
                              
                            }
                            if(tipusEspecialitat.equalsIgnoreCase("traumatologia")){
                                zonaPacient = dades[4];
                                llistaPac.afegirPacient(new traumatologia(nomPacient, edatPacient, alergiaPacient, zonaPacient));
                            }
                            if(tipusEspecialitat.equalsIgnoreCase("cardiologia")){
                                minutsPacient = Integer.parseInt(dades[4]);
                                llistaPac.afegirPacient(new cardiologia(nomPacient, edatPacient, alergiaPacient, minutsPacient));
                            }
                            if(tipusEspecialitat.equalsIgnoreCase("altres")){
                                explicacioPacient = dades[4];
                                llistaPac.afegirPacient(new altres(nomPacient, edatPacient, alergiaPacient, explicacioPacient));
                            }
                        }

                        lector.close();
                        System.out.println("Dades carregades correctament.");
                        }
                         catch (Exception e) {
                        System.out.println("Error al llegir el fitxer: " + e.getMessage());
                        }                 
                     
                    break;

                    
                case 7:
                    /**
                     * Imprimeix la llista de pacients
                     */
                    if(llistaPac.getNumPacients()==0){
                        System.out.println("No hi ha cap pacient a la sala");
                    }
                    else{
                    System.out.println(llistaPac);
                    }
                    break;
                case 8:
                    /**
                     * Busca nombre de pacients d'una especialitat
                     */
                    boolean correcte=false;
                    String tipus="";
                   

                    if(llistaPac.getNumPacients()==0){
                    System.out.println("No hi ha cap pacient a la sala d'espera de moment.");
                    }else{

                    System.out.println("Indica la espcecialitat:");
                    while(!correcte){
                        try{
                        tipus = teclat.nextLine();
                        if((!tipus.equalsIgnoreCase("traumatologia"))&&(!tipus.equalsIgnoreCase("altres"))&&(!tipus.equalsIgnoreCase("ginecologia"))&&(!tipus.equalsIgnoreCase("cardiologia"))){
                            throw new LlistaPacientsException("Introdueix una especialitat vàlida (ginecologia, cardiologia, traumatologia, altres)");
                        }
                        else{
                            correcte = true;
                        }
                        }
                        catch(LlistaPacientsException e){
                            System.out.println(e.getMessage());
                        }
                        
                    }
                        int n = llistaPac.QuantsPacientsEspecialitat(tipus);
                        System.out.println("Hi ha "+ n+ " pacients de l'especialitat "+ tipus);
                     }
                
                    break;
                    
                case 9:
                    
                    boolean EscpeCorrecta=false;
                    String t="";
                    if(llistaPac.getNumPacients()==0){
                        System.out.println("No hi ha cap pacient a la sala");
                    }
                    else{
                        System.out.println("Indica l'espcecialitat:");
                        while(!EscpeCorrecta){
                            try{
                                t = teclat.nextLine();
                                if((!t.equalsIgnoreCase("traumatologia"))&&(!t.equalsIgnoreCase("altres"))&&(!t.equalsIgnoreCase("ginecologia"))&&(!t.equalsIgnoreCase("cardiologia"))){
                                    throw new LlistaPacientsException("Introdueix una especialitat vàlida (ginecologia, cardiologia, traumatologia, altres)");
                                }
                                else{
                                    EscpeCorrecta = true;
                                }
                                }
                                catch(LlistaPacientsException e){
                                    System.out.println(e.getMessage());
                            }            
                        }
                        /**
                         * grau més urgent d'especialitat
                         */
                        double resposta = llistaPac.GrauMesUrg(t);
                        System.out.println("El grau més urgent de l'especialitat "+ t+ " és de "+resposta+".");
                    }
                    break;
                case 10:
                    /**
                     * nombre de pacients amb al·lèrgia
                     */
                    if(llistaPac.getNumPacients()==0){
                        System.out.println("No hi ha cap pacient a la sala");
                    }
                    else{
                        System.out.println("Hi ha "+ llistaPac.QuantsPacientsAlergia()+ " pacients amb al·lèrgies.");
                    }
                    break;
                case 11:
                    /**
                     * minuts posteriors inici de símptomes
                     */
                    if(llistaPac.getNumPacients()==0){
                        System.out.println("No hi ha cap pacient a la sala");
                    }
                    else{
                        int min=0;
                        boolean correct11=false;
                        System.out.println("Amb quants minuts d'anterioritat vols mirar?");
                        while(!correct11){
                            try{
                                min = Integer.parseInt(teclat.nextLine());
                                if(min<=0){
                                    throw new LlistaPacientsException("Introdueix un nombre vàlid");
                                }
                                else{correct11=true;}
                            }
                            catch(NumberFormatException e){
                                System.out.println("Introdueix un numero valid.");
                            }
                            catch(LlistaPacientsException e){
                                System.out.println(e.getMessage());
                            }
                        }
                        System.out.println("Hi ha " +llistaPac.cardioXmin(min) + " pacients");
                    }
                    break;
                case 12:
                    /**
                     * nombre pacients amb diabetis gestacional
                     */
                    if(llistaPac.getNumPacients()==0){
                        System.out.println("No hi ha cap pacient a la sala");
                    }
                    else{
                        System.out.println("Hi ha " + llistaPac.quantsDiabetisGestacional()+ " pacients amb diabetis gestacional.");
                    }
                    break;
            }
            mostraMenu();

            boolean correct = false;
            while(!correct){
            try{
            numero=Integer.parseInt(teclat.nextLine());
            if((numero>13)||(numero<1)){
                throw new LlistaPacientsException("Les opcions van de 1 a 13");
            
            }
            else{
                correct = true;
            }
            }
            catch(LlistaPacientsException e){
                System.out.println(e.getMessage());
            }
            catch(NumberFormatException e){
                System.out.println("Introdueix un numero valid de 1 a 13");
            }
             }
        }
        teclat.close();
       
    }

    /**
     * Mètode per mostrar el menú
     */
  public static void mostraMenu(){
    System.out.println("Què vols fer?\n" +
        "1. Afegir dades d'un pacient\n" +
        "2. Assignar un grau d'urgència a un pacient\n" +
        "3. Incrementar grau d'urgència a tothom\n" +
        "4. Treure pacient més urgent de llista espera\n" +
        "5. Guardar la informació de pacients en un document\n" +
        "6. Carregar dades pacients des de fitxer\n" +
        "7. Mostrar sala d'espera\n" +
        "8. Quants pacients tinc d'especialitat?\n" +
        "9. Quin es grau urgencia major d'especialitat?\n" +
        "10. Quants pacients hi ha amb al·lèrgies?\n" +
        "11. Quants pacients de cardio hi ha amb més de x min després inici de símptomes?\n" +
        "12. Quantes dones amb diabetis gestacional hi ha? \n"+
        "13. Sortir");
    }

}