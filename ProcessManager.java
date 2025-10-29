import java.util.ArrayList;

public class ProcessManager {

    private final ArrayList <Process> processes = new ArrayList<Process>();
    private int date = 0;
    private Process running = null;

    private final ProcessSelector selector;
    private final QuantumExec quantumExec;

    public ProcessManager(ProcessSelector selector, QuantumExec quantumExec) {
        this.selector = selector;
        this.quantumExec = quantumExec;
    }

    // constructeur par défaut (RoundRobin + exécution basique)
    public ProcessManager() {
        this(new RoundRobin(), new BasicQuantumExec());
    }

    public void add(Process p) {
        processes.add(p);
        System.out.println(p.getName() + " new");
    }

    public void execQuantum(int nbQuantum) {
        for (int i = 0; i < nbQuantum; i++) {
            quantumExec.execQuantum(this);
        }
    }

    // getters / setters nécessaires
    public ArrayList<Process> getProcesses() {
        return processes;
    }   
    public int getDate() {
        return date;
    }
    public void setDate(int date) {
        this.date = date;
    }
    public Process getRunning() {
        return running;
    }
    public void setRunning(Process running) {
        this.running = running;
    }
    public ProcessSelector getSelector() {
        return selector;
    }
}
