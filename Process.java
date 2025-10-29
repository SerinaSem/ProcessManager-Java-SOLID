public abstract class Process {

    enum State {
        READY, RUNNING, BLOCKED
    };

    private final String name;
    private State state = State.READY;
    private int lastExecDate = 0;

    public Process(String name) {
        this.name = name;
    }

    // Méthode commune : exécute un quantum, affiche et mémorise la date
    public void execQuantum(int date) {
        System.out.println(date + ":" + name);
        lastExecDate = date;
    }

    // Gestion des signaux (identique pour tous les processus)
    public void handleSignal(String signal) {
        switch (signal) {
            case "block":
                if (state == State.RUNNING) {
                    System.out.println(name + " blocked");
                    state = State.BLOCKED;
                }
                break;
            case "unblock":
                if (state == State.BLOCKED) {
                    System.out.println(name + " unblocked");
                    state = State.READY;
                }
                break;
            case "sleep":
                if (state == State.RUNNING) {
                    state = State.READY;
                }
                break;
            case "awake":
                if (state == State.READY) {
                    state = State.RUNNING;
                }
        }
    }

    public boolean isReady() {
        return state == State.READY;
    }

    //Méthode abstraite à implémenter dans les sous-classes
    public abstract boolean isOver();

    /* - getters -*/
    public int getLastExecDate() {
        return lastExecDate;
    }

    public String getName() {
        return name;
    }

}
