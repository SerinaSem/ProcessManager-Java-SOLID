import java.util.*;

public class BasicQuantumExec implements QuantumExec {
    
    @Override
    public void execQuantum(ProcessManager pm) {
        ArrayList<Process> processes = pm.getProcesses();
        Process running = pm.getRunning();
        ProcessSelector selector = pm.getSelector();

        Process next = selector.selectNext(processes);

        if (next != null) {
            if (running != null) running.handleSignal("sleep");

            next.handleSignal("awake");
            pm.setRunning(next);
            next.execQuantum(pm.getDate());

            if (next.isOver()) {
                processes.remove(next);
                if (pm.getRunning() == next) pm.setRunning(null);
            }
        }

        pm.setDate(pm.getDate() + 1);
    }
}
