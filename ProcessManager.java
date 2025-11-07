import java.util.ArrayList;

public class ProcessManager {

    private final ArrayList<Process> processes = new ArrayList<>();
    private int date = 0;

    // Délégation (composition)
    private final ProcessSelection processSelection = new RoundRobin();
    private final QuantumExec quantumExec = new BasicQuantumExec();

    public void add(Process process) {
        processes.add(process);
        System.out.println(process + " added");
    }

    public void remove(Process process) {
        processes.remove(process);
    }

    public Process selectNext() {
        return processSelection.selectNext(processes);
    }

    public void execQuantum(int nbQuantum) {
        quantumExec.execQuantum(this, nbQuantum);
    }

    // Getters/Setters
    public int getDate() {
        return date;
    }

    public void setDate(int date) {
        this.date = date;
    }
}
