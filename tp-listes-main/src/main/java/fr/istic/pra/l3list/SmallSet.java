package fr.istic.pra.l3list;

import java.util.Arrays;

import fr.istic.pra.lang.L3Collection;


public class SmallSet implements L3Collection<Integer> {

    /**
     * taille de l'ensemble
     */
    public static final int SET_SIZE = 256;

    /**
     * Ensemble est représenté comme un tableau de booléens.
     */
    private boolean[] tab = new boolean[SET_SIZE];

    /**
     * Crée un ensemble vide.
     */
    public SmallSet() {
        Arrays.fill(this.tab, false);
    }

    /**
     * Crée un ensemble à partir d'un tableau de booléens.
     *
     * @param array tableau d'entrée
     */
    public SmallSet(boolean[] array) {
        if (array.length != SET_SIZE) {
            throw new IllegalArgumentException("Le tableau doit avoir une taille de 256.");
        }
        this.tab = Arrays.copyOf(array, SET_SIZE);
    }

    /**
     * Crée une copie d'un autre SmallSet.
     *
     * @param set ensemble à copier
     */
    public SmallSet(SmallSet set) {
        this.tab = Arrays.copyOf(set.tab, SET_SIZE);
    }

    /**
     * @return nombre de valeurs appartenant à l’ensemble
     */
    @Override
    public int size() {
        int count = 0;
        for (boolean b : this.tab) {
            if (b) {
                count++;
            }
        }
        return count;
    }

    /**
     * @param x valeur à tester
     * @return true, si l’entier x appartient à l’ensemble, false sinon
     */
    @Override
    public boolean contains(Integer x) {
        if (x < 0 || x >= SET_SIZE) {
            return false;
        }
        return this.tab[x];
    }

    /**
     * @return true, si l’ensemble est vide, false sinon
     */
    @Override
    public boolean isEmpty() {
        for (boolean b : this.tab) {
            if (b) {
                return false;
            }
        }
        return true;
    }

    /**
     * Ajoute x à l’ensemble (sans effet si x déjà présent)
     *
     * @param x valeur à ajouter
     * @pre 0 <= x <= 255
     */
    @Override
    public void add(Integer x) {
        if (x >= 0 && x < SET_SIZE) {
            this.tab[x] = true;
        }
    }

    /**
     * Retire x de l’ensemble (sans effet si x n’est pas présent)
     *
     * @param x valeur à supprimer
     * @pre 0 <= x <= 255
     */
    @Override
    public void remove(Integer x) {
        if (x >= 0 && x < SET_SIZE) {
            this.tab[x] = false;
        }
    }

    /**
     * Ajoute à l’ensemble les valeurs deb, deb+1, deb+2, ..., fin.
     *
     * @param begin début de l’intervalle
     * @param end   fin de l’intervalle
     * @pre 0 <= begin <= end <= 255
     */
    public void addInterval(int begin, int end) {
        if (begin >= 0 && end < SET_SIZE && begin <= end) {
            for (int i = begin; i <= end; i++) {
                this.tab[i] = true;
            }
        }
    }

    /**
     * Retire de l’ensemble les valeurs deb, deb+1, deb+2, ..., fin.
     *
     * @param begin début de l’intervalle
     * @param end   fin de l’intervalle
     * @pre 0 <= begin <= end <= 255
     */
    public void removeInterval(int begin, int end) {
        if (begin >= 0 && end < SET_SIZE && begin <= end) {
            for (int i = begin; i <= end; i++) {
                this.tab[i] = false;
            }
        }
    }

    /**
     * this devient l'union de this et set2
     *
     * @param set2 deuxième ensemble
     */
    @Override
    public void union(L3Collection<Integer> set2) {
        if (!(set2 instanceof SmallSet)) {
            return;
        }
        SmallSet other = (SmallSet) set2;
        for (int i = 0; i < SET_SIZE; i++) {
            this.tab[i] = this.tab[i] || other.tab[i];
        }
    }

    /**
     * this devient l'intersection de this et set2
     *
     * @param set2 deuxième ensemble
     */
    @Override
    public void intersection(L3Collection<Integer> set2) {
        if (!(set2 instanceof SmallSet)) {
            this.clear();
            return;
        }
        SmallSet other = (SmallSet) set2;
        for (int i = 0; i < SET_SIZE; i++) {
            this.tab[i] = this.tab[i] && other.tab[i];
        }
    }

    /**
     * this devient la différence de this et set2
     *
     * @param set2 deuxième ensemble
     */
    @Override
    public void difference(L3Collection<Integer> set2) {
        if (!(set2 instanceof SmallSet)) {
            return;
        }
        SmallSet other = (SmallSet) set2;
        for (int i = 0; i < SET_SIZE; i++) {
            this.tab[i] = this.tab[i] && !other.tab[i];
        }
    }

    /**
     * this devient la différence symétrique de this et set2
     *
     * @param set2 deuxième ensemble
     */
    @Override
    public void symmetricDifference(L3Collection<Integer> set2) {
        if (!(set2 instanceof SmallSet)) {
            return;
        }
        SmallSet other = (SmallSet) set2;
        for (int i = 0; i < SET_SIZE; i++) {
            this.tab[i] = this.tab[i] ^ other.tab[i];
        }
    }

    /**
     * this devient le complément de this.
     */
    public void complement() {
        for (int i = 0; i < SET_SIZE; i++) {
            this.tab[i] = !this.tab[i];
        }
    }

    /**
     * this devient l'ensemble vide.
     */
    @Override
    public void clear() {
        Arrays.fill(this.tab, false);
    }

    /**
     * @param set2 second ensemble
     * @return true, si this est inclus dans set2, false sinon
     */
    @Override
    public boolean isIncludedIn(L3Collection<Integer> set2) {
        if (!(set2 instanceof SmallSet)) {
            return this.isEmpty();
        }
        SmallSet other = (SmallSet) set2;
        for (int i = 0; i < SET_SIZE; i++) {
            if (this.tab[i] && !other.tab[i]) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        } else {
            SmallSet other = (SmallSet) obj;
            return Arrays.equals(this.tab, other.tab);
        }
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < SET_SIZE; ++i) {
            if (tab[i]) {
                result.append(i + " ");
            }
        }
        return result.toString();
    }
}
