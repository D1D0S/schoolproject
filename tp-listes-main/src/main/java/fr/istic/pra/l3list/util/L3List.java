package fr.istic.pra.l3list.util;

import fr.istic.pra.lang.L3Collection;
import fr.istic.pra.lang.L3Iterator;

/**
 * liste en double chainage par references
 */
public class L3List<T> implements L3Collection<T> {

    /**
     * Premier élément de la liste
     */
    private Element flag;

    /**
     * Un élément d'une liste chainé connait sa valeur son voisin de gauche et son
     * voisin de droite
     */
    private class Element {
        public T value;
        public Element left, right;
    }
    /**
     * Crée une copie superficielle de la liste. Le flag n'est pas copié.
     * @return une nouvelle L3List contenant les mêmes références d'éléments.
     */
    public L3List<T> l3Copy() {
        L3List<T> copy = new L3List<T>();
        L3ListIterator it = this.l3Iterator();
        while (!it.isOnFlag()) {
            copy.add(it.getValue());
            it.goForward();
        }
        return copy;
    }

    /**
     * Iterateur specifique au L3LinkedList
     */
    private class L3ListIterator implements L3Iterator<T> {
        private Element current;

        /**
         * Place l'élément courant sur les premier élément a droite du flag,
         * donc le prmeier élément a avoir une valeur
         */
        public L3ListIterator() {
            this.current = flag.right;
        }

        /**
         * passe au pochain élément de la liste
         */
        public void goForward() {
            if (!isOnFlag()) {
                current = current.right;
            }
        }

        /**
         * passe a l'élément précédent de la liste
         */
        public void goBackward() {
            if (!isOnFlag()) {
                current = current.left;
            }
        }

        /**
         * place le current sur le premier élement après la sentinelle
         */
        @Override
        public void restart() {
            current = flag.right;
        }

        /**
         * * @return true si l'élément courant est le flag, false sinon
         */
        public boolean isOnFlag() {
            return current == flag;
        }

        /**
         * enlève un élement de la liste et déplace le curseur vers l'élément suivant
         */
        @Override
        public void remove() {
            if (isOnFlag()) {
                return;
            }
            Element toRemove = current;
            current.left.right = current.right;
            current.right.left = current.left;
            current = current.right;
            toRemove.left = null;
            toRemove.right = null;
            toRemove.value = null;
        }

        /**
         * * @return le valeur de l'élément courant
         */
        @Override
        public T getValue() {
            return current.value;
        }

        /**
         * Avance le curseur sur l'élément suivant
         * * @return la valeur de l'élément passé
         */
        @Override
        public T nextValue() {
            if (isOnFlag()) {
                return null;
            }
            T value = current.value;
            goForward();
            return value;
        }

        /**
         * Ajoute un élément à gauche de l'élément courant
         * * @param var1 élement à ajouter
         */
        public void addLeft(T v) {
            Element newElement = new Element();
            newElement.value = v;
            newElement.right = current;
            newElement.left = current.left;
            current.left.right = newElement;
            current.left = newElement;
        }

        /**
         * Ajoute un élément à droite de l'élément courant
         * * @param var1 élement à ajouter
         */
        public void addRight(T v) {
            Element newElement = new Element();
            newElement.value = v;
            newElement.left = current;
            newElement.right = current.right;
            current.right.left = newElement;
            current.right = newElement;
        }

        /**
         * initialise la valeur de l'élement courant
         * * @param var1 valeur de l'élément à initialiser
         */
        public void setValue(T v) {
            if (!isOnFlag()) {
                current.value = v;
            }
        }
    }

    /**
     * Créer une nouvelle L3LinkedList avec uniquement un flag qui a comme left et right lui même
     */
    public L3List() {
        flag = new Element();
        flag.left = flag;
        flag.right = flag;
    }

    /**
     * créer un nouvel iterateur sur this
     * * @return
     */
    public L3ListIterator l3Iterator() {
        return new L3ListIterator();
    }

    /**
     * Vérifie si la liste contient uniquement un flag
     * * @return true si il y a seulement le flag
     */
    public boolean isEmpty() {
        return flag.left == flag && flag.right == flag;
    }

    /**
     * Déreférence tous les éléments de la liste sauf le flag
     * Réinitialise tous les itérateurs
     */
    public void clear() {
        flag.left = flag;
        flag.right = flag;
    }

    @Override
    public boolean contains(T value) {
        L3ListIterator it = l3Iterator();
        while (!it.isOnFlag()) {
            if (it.getValue().equals(value)) {
                return true;
            }
            it.goForward();
        }
        return false;
    }

    @Override
    public void remove(T value) {
        L3ListIterator it = l3Iterator();
        while (!it.isOnFlag()) {
            if (it.getValue().equals(value)) {
                it.remove();
                return;
            }
            it.goForward();
        }
    }

    @Override
    public int size() {
        int count = 0;
        L3ListIterator it = l3Iterator();
        while (!it.isOnFlag()) {
            count++;
            it.goForward();
        }
        return count;
    }

    /**
     * Ajoute un élement après le flag
     * * @param v élément à ajouter
     */
    public void addHead(T v) {
        L3ListIterator it = l3Iterator();
        it.addLeft(v);
    }

    /**
     * Ajoute un élément avant le flag
     * * @param v élément à ajouter
     */
    public void addTail(T v) {
        L3ListIterator it = l3Iterator();
        it.goBackward();
        it.addRight(v);
    }

    /**
     * Par contrat avec L3Collection, L3List doit 
     * avoir un add par défaut
     */
    @Override
    public void add(T value) {
        this.addTail(value);
    }

    /**
     * Initialise la valeur du flag
     * @param v
     */
    public void setFlag(T v) {
        flag.value = v;
    }

    @Override
    public String toString() {
        String s = "contenu de la liste : \n";
        L3ListIterator p = l3Iterator();
        while (!p.isOnFlag()) {
            s = s + p.getValue().toString() + " ";
            p.goForward();
        }
        return s;
    }
}
