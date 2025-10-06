package fr.istic.pra.l3list;

import fr.istic.pra.l3list.util.L3List; // a décommenter en partie 3.2
// import fr.istic.pra.list.util.L3List; // a commenté en partie 3.2
//import fr.istic.pra.list.SmallSet; // a commenté en partie 3.3
//import fr.istic.pra.list.SubSet; // a commenté en partie 3.2
import fr.istic.pra.l3list.SmallSet; // a décommenter en partie 3.3
import fr.istic.pra.l3list.SubSet; // a décommenter en partie
import fr.istic.pra.lang.L3Collection;
import fr.istic.pra.lang.L3Iterator;

public class MySet extends L3List<SubSet> {

    /**
     * Borne superieure pour les rangs des sous-ensembles.
     */
    public static final int MAX_RANG = Integer.MAX_VALUE / SmallSet.SET_SIZE;
    public L3Iterator<SubSet> it;

    /**
     * Créer un MySet comme étant une liste chainé avec un Subset qui sert de
     * flag.
     */
    public MySet() {
        super();
        super.setFlag(new SubSet(MAX_RANG, new SmallSet()));
        this.it = super.l3Iterator();
    }

    // -------------------------------------------------------------------------- //
    // --------------- Appartenance, Ajout, Suppression, Cardinal --------------- //
    // -------------------------------------------------------------------------- //

    /**
     * @param value valeur à tester
     * @return true si valeur appartient à l'ensemble, false sinon
     */
    public boolean contains(int value) {
        // Calculer le rang (division entière) et le modulo de la valeur à ajouter comme smallset
        int rank = value / SmallSet.SET_SIZE;
        int modulo = value % SmallSet.SET_SIZE;

        // Mettre l'itérateur sur la tête de liste pour parcourir la liste depuis le début
        it.restart();
        
        // Parcourir la liste pour trouver le SubSet avec le bon rang
        while (!it.isOnFlag() && it.getValue().getRank() < rank) {
            it.goForward();
        }

        // Si l'itérateur est sur le flag ou si le rang ne correspond pas, la valeur n'est pas présente
        if (it.isOnFlag() || it.getValue().getRank() != rank) {
            return false;
        }

        // Vérifier si le SmallSet du SubSet correspondant contient le modulo
        return it.getValue().getSet().contains(modulo);
    }

    /**
     * Vérifie si un SubSet avec un rang specifique existe
     * @return true si un subset avec ce rang existe peut
     * importe le contenu de son SmallSet
     */
    @Override
    public boolean contains(SubSet set) {
        //l'itérateur à la tête pour parcourir la liste depuis le début
        it.restart();
        
        // Parcourir la liste pour trouver le SubSet avec le même rang
        while (!it.isOnFlag() && it.getValue().getRank() < set.getRank()) {
            it.goForward();
        }

        // Si l'itérateur n'est pas sur le flag et que le rang correspond, le SubSet est présent
        return !it.isOnFlag() && it.getValue().getRank() == set.getRank();
    }

    /**
     * Ajouter element à this,
     *
     * @param value valuer à ajouter.
     */
    public void add(int value) {
        // Calculer le rang et le modulo de la valeur
        int rank = value / SmallSet.SET_SIZE;
        int modulo = value % SmallSet.SET_SIZE;

        // Mettre en tête de liste l'itérateur
        it.restart();

        // Parcourir pour trouver la bonne position pour le nouveau SubSet (s'il n'existe pas déjà)
        while (!it.isOnFlag() && it.getValue().getRank() < rank) {
            it.goForward();
        }

        // Si le SubSet n'existe pas (soit on est sur le flag, soit le rang est différent)
        if (it.isOnFlag() || it.getValue().getRank() != rank) {
            // Créer un nouveau SmallSet et y ajouter le modulo
            SmallSet newSmallSet = new SmallSet();
            newSmallSet.add(modulo);
            // Créer un nouveau SubSet
            SubSet newSubSet = new SubSet(rank, newSmallSet);
            // Ajouter le nouveau SubSet dans la liste à la bonne position
            it.addLeft(newSubSet);
        } else {
            // Si le SubSet existe déjà, ajouter simplement le modulo à son SmallSet
            it.getValue().getSet().add(modulo);
        }
    }

    /**
     * Ajoute un SubSet au bon endroit dans le MySet
     */
    @Override
    public void add(SubSet subset) {
        // Si le SmallSet du SubSet est vide, on ne l'ajoute pas
        if (subset.getSet().isEmpty()) {
            return;
        }
        
        // Redémarrer l'itérateur
        it.restart();

        // Parcourir pour trouver la bonne position pour le SubSet
        while (!it.isOnFlag() && it.getValue().getRank() < subset.getRank()) {
            it.goForward();
        }

        // Si l'itérateur n'est pas sur le flag et que le rang correspond, cela signifie que le SubSet existe déjà
        // On ne l'ajoute pas à nouveau, car chaque rang doit être unique
        if (!it.isOnFlag() && it.getValue().getRank() == subset.getRank()) {
            return;
        }

        // Ajouter le SubSet dans la liste
        it.addLeft(subset);
    }

    /**
     * Supprimer element de this.
     *
     * @param element valeur à supprimer
     */
    public void remove(int value) {
        // Calculer le rang et le modulo de la valeur
        int rank = value / SmallSet.SET_SIZE;
        int modulo = value % SmallSet.SET_SIZE;

        // Redémarrer l'itérateur
        it.restart();

        // Parcourir pour trouver le SubSet avec le bon rang
        while (!it.isOnFlag() && it.getValue().getRank() < rank) {
            it.goForward();
        }

        // Si le SubSet existe
        if (!it.isOnFlag() && it.getValue().getRank() == rank) {
            // Supprimer le modulo du SmallSet
            it.getValue().getSet().remove(modulo);
            
            // Si le SmallSet devient vide, le SubSet entier doit être supprimé de la liste (selon les règles)
            if (it.getValue().getSet().isEmpty()) {
                it.remove();
            }
        }
    }

    @Override
    public void remove(SubSet subset) {
        // Redémarrer l'itérateur
        it.restart();

        // Parcourir pour trouver le SubSet à supprimer
        while (!it.isOnFlag() && !it.getValue().equals(subset)) {
            it.goForward();
        }

        // Si le SubSet est trouvé, le supprimer de la liste
        if (!it.isOnFlag()) {
            it.remove();
        }
    }

    /**
     * @return nombre de valeur dans l'ensemble this
     */
    @Override
    public int size() {
        int count = 0;
        it.restart();
        // Parcourir tous les SubSets
        while (!it.isOnFlag()) {
            // Ajouter la taille de chaque SmallSet à la taille totale
            count += it.getValue().getSet().size();
            it.goForward();
        }
        return count;
    }

   /**
     * @param set2 deuxième ensemble
     * @return true si this est inclus dans set2, false sinon
     */
    @Override
    public boolean isIncludedIn(L3Collection<SubSet> set2) {
        // On crée des itérateurs locaux pour garantir qu'aucune autre méthode n'interfère
        L3Iterator<SubSet> currentIt = this.l3Iterator(); 
                
        MySet otherSet = (MySet) set2;
        L3Iterator<SubSet> otherIt = otherSet.l3Iterator();
        currentIt.restart();
 
        while (!currentIt.isOnFlag() && !otherIt.isOnFlag()) {
            int currentRank = currentIt.getValue().getRank();
            int otherRank = otherIt.getValue().getRank();
 
            if (currentRank < otherRank) {
                // Rang de 'this' présent, mais pas encore atteint dans 'otherSet'
                // C'est une erreur d'inclusion (this contient un élément que otherSet n'a pas)
                return false;
            } else if (otherRank < currentRank) {
                // Rang de 'otherSet' présent, mais pas dans 'this'
                // Ce n'est pas une erreur d'inclusion, on avance dans otherSet
                otherIt.goForward();
            } else {
                // Rangs égaux, vérifier l'inclusion du SmallSet
                if (!currentIt.getValue().getSet().isIncludedIn(otherIt.getValue().getSet())) {
                    return false;
                }
                currentIt.goForward();
                otherIt.goForward();
            }
        }
 
        // Si la boucle se termine, otherIt est nécessairement sur le flag.
        // S'il reste des éléments dans 'this' (currentIt n'est pas sur le flag), alors this n'est pas inclus.
        if (!currentIt.isOnFlag()) {
            return false;
        }
 
        return true;
    }
 

    // -------------------------------------------------------------------------- //
    // ------------------------ Difference, Intersection ------------------------ //
    // -------------------------------------------------------------------------- //

    /**
     * This devient la différence de this et set2.
     *
     * @param otherSet deuxième ensemble
     */
    @Override
    public void difference(L3Collection<SubSet> otherSet) {
        if (this == otherSet) {
            this.clear();
            return;
        }
 
        L3Iterator<SubSet> otherIt = otherSet.l3Iterator();
        it.restart();
        
        while (!it.isOnFlag() && !otherIt.isOnFlag()) {
            int currentRank = it.getValue().getRank();
            int otherRank = otherIt.getValue().getRank();

            if (currentRank < otherRank) {
                // Avancer dans "this"
                it.goForward();
            } else if (otherRank < currentRank) {
                // Avancer dans "otherSet"
                otherIt.goForward();
            } else {
                // Rangs égaux, on fait la différence des SmallSets
                it.getValue().getSet().difference(otherIt.getValue().getSet());
                
                // Si le SmallSet devient vide, on le supprime de "this"
                if (it.getValue().getSet().isEmpty()) {
                    it.remove();
                } else {
                    it.goForward();
                }
                otherIt.goForward();
            }
        }
    }

    /**
     * This devient l'intersection de this et set2.
     *
     * @param otherSet deuxième ensemble
     */
    @Override
    public void intersection(L3Collection<SubSet> otherSet) {
        L3Iterator<SubSet> otherIt = otherSet.l3Iterator();
        it.restart();
        
        while (!it.isOnFlag() && !otherIt.isOnFlag()) {
            int currentRank = it.getValue().getRank();
            int otherRank = otherIt.getValue().getRank();

            if (currentRank < otherRank) {
                // Si le rang de "this" est plus petit, il ne fait pas partie de l'intersection, on le supprime
                it.remove();
            } else if (otherRank < currentRank) {
                // Si le rang de "otherSet" est plus petit, on passe au suivant
                otherIt.goForward();
            } else {
                // Rangs égaux, on fait l'intersection des SmallSets
                it.getValue().getSet().intersection(otherIt.getValue().getSet());
                
                // Si le SmallSet devient vide, on le supprime de "this"
                if (it.getValue().getSet().isEmpty()) {
                    it.remove();
                } else {
                    it.goForward();
                }
                otherIt.goForward();
            }
        }
        
        // Supprimer les éléments restants dans "this"
        while (!it.isOnFlag()) {
            it.remove();
        }
    }

    // -------------------------------------------------------------------------- //
    // --------------------------- Affichage ----------------------------------- //
    // -------------------------------------------------------------------------- //

    /**
     * @return l'ensemble this sous forme de chaîne de caractères.
     */
    @Override
    public String toString() {
        if (this.isEmpty())
            return "";
        StringBuilder result = new StringBuilder();
        int count = 0;
        it.restart();
        while (!it.isOnFlag()) {
            result.append(formatSubSet(it.getValue(), count));
            it.goForward();
        }
        return result.toString();
    }

    private String formatSubSet(SubSet subSet, int count) {
        StringBuilder result = new StringBuilder();
        int startValue = subSet.getRank() * 256;
        for (int i = 0; i < 256; ++i) {
            if (subSet.getSet().contains(i)) {
                StringBuilder number = new StringBuilder(String.valueOf(startValue + i));
                int numberLength = number.length();
                for (int j = 6; j > numberLength; --j) {
                    number.append(" ");
                }
                result.append(number);
                count++;
                if (count == 10) {
                    result.append("\n");
                    count = 0;
                }
            }
        }
        return result.toString();
    }
}
