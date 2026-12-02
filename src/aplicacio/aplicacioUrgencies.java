package aplicacio;

import java.util.Scanner;

import llista.LlistaPacients;
import model.altres;
import model.traumatologia;
import model.cardiologia;
import model.*;

public class aplicacioUrgencies{
    static Scanner teclat = new Scanner(System.in);
    public static void main(String[] args) {
       LlistaPacients llistaPac = new LlistaPacients(30);

        // Classe main. Aqui serà on s'entrin les dades per poder executrar el programa.

        //utilitzem el menú
        int numero;
        mostraMenu();
        numero=Integer.parseInt(teclat.nextLine());
        while (numero !=12){
            switch(numero){
                case 1:
                    String nom;
                    int edat;
                    String especialitat;
                    pacient p;
                    System.out.println("Digues les dades del nou pacient");
                    System.out.println("Com es diu");
                    nom=teclat.nextLine();
                    System.out.println("Quants anys te?");
                    edat=Integer.parseInt(teclat.nextLine());
                    System.out.println("Quina és l'especialitat? digues ginecologia, cardiologia, traumatologia o altres");
                    especialitat=teclat.nextLine();
                    switch(especialitat){
                        case "ginecologia":
                            //pregunta primer fill
                            //pregunta diabetis
                            //decidir si setters o posat a capçalera
                            p = new ginecologia(nom, edat);
                            break;
                        case "cardiologia":
                            p = new cardiologia(nom, edat);
                            break;
                        case "traumatologia":
                            p = new traumatologia(nom, edat);
                            break;
                        case "altres":
                           p = new altres(nom, edat);
                           break;
                           
                    }

                    llistaPac.afegirPacient(p);
                    break;
                    
                case 2:
                    llistaPac.assignarGrauUrgencia();
                    break;

                case 3: 
                    int grau;
                    System.out.println("Quin és el grau d'urgència que vols incrementar");
                    grau=Integer.parseInt(teclat.nextLine());
                    llistaPac.incrementarUrgencia(grau);
                    break;
                case 4:
                    // codi
                case 5: 
                    //codi
                case 6:
                    //codi
                case 7:
                    llistaPac.getPacientsSala();
                    break;
                case 8:
                    //codi
                case 9:
                    //codi
                case 10:
                    //codi
                case 11:
                    //codi
            }
            mostraMenu();
            numero=Integer.parseInt(teclat.nextLine());
        }
       
    }


    public static void mostraMenu(){
       System.out.println("Què vols fer?");
       System.out.println("1. Afegir dades d'un pacient");
       System.out.println("2. Assignar un grau d'urgència a un pacient"); 
       System.out.println("3. Incrementar grau d'urgència a tothom"); 
       System.out.println("4. Treure pacient més urgent de llista espera");
       System.out.println("5. Guardar la informacio de pacients en un document");
       System.out.println("6. Carregar dades pacients des de fitxer");
       System.out.println("7. Mostrar sala d'espera");
       System.out.println("8. Quants pacients tinc d'especialitat?");
       System.out.println("9. Quin es grau urgencia major d'especialitat");
       System.out.println("10. Quants pacients hi ha amb al·lèrgies?");
       System.out.println("11. Quants pacients de cardio hi ha amb més de 10 min després inici de símptomes?");
       System.out.println("12. Sortir");           
    }

}