package org.spitali;

import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.List;

public class HospitalSystem {
    private PriorityQueue<Pacienti> radhaTriage = new PriorityQueue<>();
    private BurimetSpitalore burimet;
    private List<String> historiku = new ArrayList<>();

    public HospitalSystem(int mjeke, int dhoma) {
        this.burimet = new BurimetSpitalore(mjeke, dhoma);
    }

    public void shtoPacient(Pacienti p) {
        System.out.println("[TRIAGE] Pacienti " + p.getEmri() + " u shtua me urgjence " + p.getNiveliUrgjences());
        radhaTriage.add(p);
    }

    public void procesoRadhen() {
        while (!radhaTriage.isEmpty()) {
            if (burimet.kaBurime()) {
                Pacienti p = radhaTriage.poll();
                trajtoPacientin(p);
            } else {
                System.out.println("[ALERTI] Nuk ka burime të mjaftueshme! Duke pritur...");
                break;
            }
        }
    }

    private void trajtoPacientin(Pacienti p) {
        new Thread(() -> {
            burimet.occupyResources();
            try {
                p.setFazaAktuale("Diagnostikim");
                System.out.println("-> Duke trajtuar: " + p.getEmri() + " | Mjekë të lirë: " + burimet.getMjekeTeLire());

                Thread.sleep(3000); // Simulon kohën e trajtimit

                p.setFazaAktuale("Rikuperim");
                historiku.add("Pacienti " + p.getEmri() + " u trajtua me sukses.");
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                burimet.releaseResources();
                System.out.println("<- Përfundoi: " + p.getEmri());
            }
        }).start();
    }
}
