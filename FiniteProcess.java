public class FiniteProcess extends Process {

    private int timeLeft;

    public FiniteProcess(String name, int duration) {
        super(name);
        timeLeft = duration;
    }

    @Override
    public boolean execQuantum(int date) {
        super.execQuantum(date); // exécute le comportement commun
        timeLeft--;              // décrémente la durée restante
        return timeLeft != 0;
    }

    @Override
    public boolean IsOver() {
        return timeLeft == 0;
    }

    @Override
    public String toString() {
        return super.toString() ;
    }
}
