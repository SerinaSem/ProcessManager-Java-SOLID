public abstract class Process {

    // --- Attributs communs à tous les processus ---
    private final String name;
    private boolean ready = true;
    private int lastExecDate = 0;

    // --- Constructeur ---
    public Process(String name) {
        this.name = name;
    }

    // --- Méthode exécutée à chaque quantum ---
    // Affiche "date : nom" et met à jour la date d'exécution.
    public boolean execQuantum(int date) {
        System.out.println(date + " :" + this);
        lastExecDate = date;
        return true;
    }

    // --- Gestion de l’état ready ---
    public void block() {
        System.out.println(name + " blocked");
        ready = false;
    }

    public void unblock() {
        System.out.println(name + " unblocked");
        ready = true;
    }

    // --- Getters ---
    public int getLastExecDate() {
        return lastExecDate;
    }

    public boolean isReady() {
        return ready;
    }

    // --- Méthode abstraite : doit être redéfinie ---
    public abstract boolean IsOver();

    // --- Affichage lisible du processus ---
    @Override
    public String toString() {
        return name;
    }
}
