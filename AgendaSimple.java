/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.agenda;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author USER
 */
public class AgendaSimple {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        HashMap<String, String> agenda = new HashMap<>();
    agenda.put("Jandri Ruiz", "0925867354");
    agenda.put("Maddy Leon", "0958264554");
    agenda.put("Melody Alvarez", "0966841127");
    agenda.put("Sofia Ramirez", "0981127346");
    System.out.println("Lista de contactos:");
    for (Map.Entry<String, String> c : agenda.entrySet()){
        System.out.println(c.getKey () + " : " + c.getValue());
        
    }
    String nombre = "Melody Alvarez";
    if (agenda.containsKey(nombre)) {
            System.out.println("\nEliminando contacto de " + nombre + ": " + agenda.get(nombre));
            
        }

        agenda.remove(nombre);

        System.out.println("\nLista de Contactos:");
        for (Map.Entry<String, String> c : agenda.entrySet()) {
            System.out.println(c.getKey() + ": " + c.getValue());
        }
    }
    
}
