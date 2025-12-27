package org.spitali;

public class BurimetSpitalore {

        private int mjekeTeLire;
        private int dhomaTeLira;

        public BurimetSpitalore(int mjeke, int dhoma) {
            this.mjekeTeLire = mjeke;
            this.dhomaTeLira = dhoma;
        }

        public synchronized boolean kaBurime() {
            return mjekeTeLire > 0 && dhomaTeLira > 0;
        }

        public synchronized void occupyResources() {
            mjekeTeLire--;
            dhomaTeLira--;
        }

        public synchronized void releaseResources() {
            mjekeTeLire++;
            dhomaTeLira++;
        }

        public int getMjekeTeLire() { return mjekeTeLire; }
    }
