package com.ferragnez.party;
import java.util.Scanner;

public class CheckGuest {
    public static void main(String[] args) {
        String[] Guests = {"Dua Lipa", "Paris Hilton","Manuel Agnelli", "J-Ax", "Francesco Totti", "Ilary Blasi", "Bebe Vio", "Luis", "Pardis Zarei", "Martina Maccherone", "Rachel Zeilic"};
        Boolean isInvited = false;
        int index = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("per favore inserire il tuo nome:");
        String name = sc.nextLine();
        sc.close();

        /*  for (int i = 0; i < Guests.length; i++){
            if (Guests[i].toLowerCase().contains(name.toLowerCase())){
                isInvited = true;
                break;
            }else{
                index++;
            }
            
        } */
       while(!isInvited && index < Guests.length){
        String guestNoSpaces = Guests[index].replace(" ", "").toLowerCase();
        String nameNoSpaces = name.replace(" ", "").toLowerCase();
        if(guestNoSpaces.toLowerCase().contains(nameNoSpaces.toLowerCase())){
            isInvited = true;
        }else{
            index ++;
        }

       }
        if(isInvited){
            System.out.println("sei stato invitato");
        } else {
            System.out.println("non sei stato invitato");
        } 


    }
}
