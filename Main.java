package org.example;


import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        Map<Integer, String> muajt = new HashMap<Integer, String>();
        muajt.put(1, "Janar");
        muajt.put(2, "Shkurt");
        muajt.put(3, "Mars");
        muajt.put(4, "Prill");
        muajt.put(5, "Maj");
        muajt.put(6, "Qershor");
        muajt.put(7, "Korrik");
        muajt.put(8, "Gusht");
        muajt.put(9, "Shtator");
        muajt.put(10, "Tetor");
        muajt.put(11, "Nentor");
        muajt.put(12, "Dhjetor");

        System.out.println(muajt);

        muajt.replace(3, "Shtator");
        System.out.println(muajt);
        

    }

}