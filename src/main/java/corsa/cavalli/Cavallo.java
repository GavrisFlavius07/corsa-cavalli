package corsa.cavalli;

import java.util.Random;

public class Cavallo extends Thread {
    private final int numeroCavallo;
    private final int durataCorsa;

    public Cavallo(int numeroCavallo) {
        this.numeroCavallo = numeroCavallo;
        this.durataCorsa = new Random().nextInt(5000) + 1000;
    }

    public int getNumeroCavallo() {
        return numeroCavallo;
    }

    public int getDurataCorsa() {
        return durataCorsa;
    }

    public void run() {
        try {
            System.out.println("Il cavallo " + numeroCavallo + " sta correndo...");
            Thread.sleep(durataCorsa);
            System.out.println("Il cavallo " + numeroCavallo + " ha finito la corsa in " + durataCorsa + " ms.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public String toString() {
        return "Cavallo " + numeroCavallo + " (tempo: " + durataCorsa + " ms)";
    }
}
