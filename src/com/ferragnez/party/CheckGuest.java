package com.ferragnez.party;

import java.util.Scanner;

public class CheckGuest {

    public static void main(String[] args) {
        String[] listaInvitati = { "Dua Lipa", "Paris Hilton", "Manuel Agnelli", "J-Ax", " Francesco Totti",
                "Ilary Blasi", "Bebe Vio", "Luis, Pardis Zarei", "Martina Maccherone", "Rachel Zeilic" };

        System.out.println("Inserisci il tuo nome");
        Scanner sc = new Scanner(System.in);

        String invitato = sc.nextLine();
        sc.close();

        boolean isFound = false;
        int i = 0;
        for (int j = 0; j < listaInvitati.length; j++) {

            if (listaInvitati[j].replaceAll(" ", "").toLowerCase().equals(invitato.replaceAll(" ", "").toLowerCase())) {

                isFound = true;
                i = j;
                break;

            }

        }

        // while (i < listaInvitati.length && !isFound) {

        // if (listaInvitati[i].replaceAll(" ",
        // "").toLowerCase().equals(invitato.replaceAll(" ", "").toLowerCase())) {

        // isFound = true;
        // break;

        // } else {
        // i++;
        // }

        // }

        if (isFound) {
            System.out.println("Ciao " + listaInvitati[i] + "! Benvenuto/a alla festa dei ferragnez!");

        } else {

            System.out.println("Non sei in lista, non puoi entrare alla festa!");
        }
    }

}
