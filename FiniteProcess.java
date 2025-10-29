public class FiniteProcess extends Process {
    private int timeLeft;

    public FiniteProcess(String name, int duration) {
        super(name);
        this.timeLeft = duration;
    }

    @Override
    public void execQuantum(int date) {
        super.execQuantum(date);
        timeLeft = timeLeft - 1;
    }

    @Override
    public boolean isOver() {
        return timeLeft <= 0;
    }

}
