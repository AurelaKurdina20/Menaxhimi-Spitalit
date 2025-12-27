package org.spitali;
import java.io.Serializable;

    public class Pacienti implements Comparable<Pacienti>, Serializable {
        private String id;
        private String emri;
        private int niveliUrgjences; // 1 (Kritike) - 5 (Jo-urgjente)
        private String fazaAktuale;
        private long kohaHyrjes;

        public Pacienti(String id, String emri, int niveliUrgjences) {
            this.id = id;
            this.emri = emri;
            this.niveliUrgjences = niveliUrgjences;
            this.fazaAktuale = "Pritje";
            this.kohaHyrjes = System.currentTimeMillis();
        }

        // Prioriteti bazohet në nivelin e urgjencës (më i vogli = më prioritar)
        @Override
        public int compareTo(Pacienti tjetri) {
            return Integer.compare(this.niveliUrgjences, tjetri.niveliUrgjences);
        }

        // Getters dhe Setters
        public String getEmri() { return emri; }
        public int getNiveliUrgjences() { return niveliUrgjences; }
        public void setFazaAktuale(String faza) { this.fazaAktuale = faza; }
        public String getFazaAktuale() { return fazaAktuale; }
    }

