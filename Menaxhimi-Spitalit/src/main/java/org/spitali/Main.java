package org.spitali;

public class Main {

        public static void main(String[] args) {
            HospitalSystem spitali = new HospitalSystem(2, 5); // 2 mjekë, 5 dhoma

            // Simulimi i hyrjes së pacientëve
            spitali.shtoPacient(new Pacienti("1", "Agim Berisha", 3));
            spitali.shtoPacient(new Pacienti("2", "Blerina Hoxha", 1)); // Urgjencë maksimale
            spitali.shtoPacient(new Pacienti("3", "Artan Leka", 5));

            spitali.procesoRadhen();
        }
    }

