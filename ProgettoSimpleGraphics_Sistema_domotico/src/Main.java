import graphics.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = 1;
        Picture p = new Picture("esempio_planimetria_casa.png");
        p.draw();
        SistemaDomotico sistemaDomotico = new SistemaDomotico();

        int potenza, illuminazione;
        String colore, stato, nome;

        do {

            System.out.println("\n 1. crea una nuova lampadina \n 2. accendi una lampadina \n 3. accendi tutte \n 4. spegni tutte \n 5. rimuovi una lampadina \n 6. cambia il colore a una lampadina \n 7. cambia intensità di una lampadina \n 8. cerca una lampadina \n 9. quante lampadine ci sono \n 10. potenza totale \n 11. elenco delle lampadine \n ");
            n = in.nextInt();
            in.nextLine();
            switch (n) {
                case 1:
                    System.out.println("inserire la potenza della lampadina");
                    potenza = in.nextInt();
                    in.nextLine();
                    Lampadina lampadina = new Lampadina(potenza);
                    System.out.println("inserire il livello di illuminazione");
                    illuminazione = in.nextInt();
                    in.nextLine();
                    lampadina.setIlluminazione(illuminazione);
                    System.out.println("inserire il colore");
                    colore = in.nextLine();
                    lampadina.setColore(colore);
                    System.out.println("inserire lo stato (acceso o spento)");
                    stato = in.nextLine();
                    lampadina.setStato(stato);
                    System.out.println("inserire il nome");
                    nome = in.nextLine();
                    lampadina.setNome(nome);

                    sistemaDomotico.add(lampadina);

                    lampadina.disegna();

                    System.out.println(lampadina.toString());
                    break;
                case 2:
                    System.out.println("inserire il nome della lampadina da accendere");
                    nome = in.nextLine();
                    sistemaDomotico.accendiUnaLampadina(nome);
                    sistemaDomotico.disegnaTutte();
                    break;
                case 3:
                    sistemaDomotico.accendiLampadine();
                    sistemaDomotico.disegnaTutte();
                    break;

                case 4:
                    sistemaDomotico.spegniLampadine();
                    sistemaDomotico.disegnaTutte();
                    break;

                case 5:
                    System.out.println("inserire il nome della lampadina da rimuovere");
                    nome = in.nextLine();
                    boolean rimossa = sistemaDomotico.rimuovi(nome);
                    if (rimossa){
                        p.draw();
                        sistemaDomotico.disegnaTutte();
                    }
                    break;

                case 6:
                    System.out.println("inserire il nome della lampadina");
                    nome = in.nextLine();
                    System.out.println("inserire il colore");
                    colore = in.nextLine();
                    sistemaDomotico.cambiaColore(sistemaDomotico.posizioneLampadina(nome), colore);
                    sistemaDomotico.disegnaTutte();
                    break;

                case 7:
                    System.out.println("inserire il nome della lampadina");
                    nome = in.nextLine();
                    System.out.println("inserire l'intensita");
                    illuminazione = in.nextInt();
                    in.nextLine();
                    sistemaDomotico.cambiaIntensita(nome, illuminazione);
                    sistemaDomotico.disegnaTutte();
                    break;

                case 8:
                    System.out.println("inserire il nome della lampadina");
                    nome = in.nextLine();
                    Lampadina l = new Lampadina(50);
                    l = sistemaDomotico.cerca(nome);
                    if (l != null) {
                        System.out.println(l.toString());
                    } else {
                        System.out.println("lampadina non trovata");
                    }
                    break;

                case 9:
                    System.out.println("ci sono " + sistemaDomotico.getQuanteLampadine() + " lampadine");
                    break;

                case 10:
                    System.out.println("la potenza totale è di " + sistemaDomotico.getPotenzaAttuale() + " watt");
                    break;

                case 11:
                    System.out.println(sistemaDomotico.getElencoLampadine() + "\n");
                    break;
            }
        } while (n != 0);
        System.exit(0);
    }
}