package corsa.cavalli;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    static final int nCavalli = 10;

    public static void main(String[] args) {
        List<Cavallo> cavalli = new ArrayList<>();
        
        for (int i = 1; i <= nCavalli; i++) {
            Cavallo cavallo = new Cavallo(i);
            cavalli.add(cavallo);
            cavallo.start();  
        }

        
        for (Cavallo cavallo : cavalli) {
            try {
                cavallo.join(); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        
        Collections.sort(cavalli, (c1, c2) -> Integer.compare(c1.getDurataCorsa(), c2.getDurataCorsa()));


        System.out.println("La corsa è finita! Ecco la classifica finale:");
        for (int i = 0; i < cavalli.size(); i++) {
            System.out.println((i + 1) + "°: " + cavalli.get(i));
        }
    }
}
