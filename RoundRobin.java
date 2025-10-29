import java.util.*;

public class RoundRobin implements ProcessSelector {
    
    @Override
    public Process selectNext(ArrayList<Process> processes) { // Selection par round robin ( tourniquet )
        Process candidate = null;
        int lastDate = Integer.MAX_VALUE;
        for (Process process : processes) {
            if (process.isReady() && process.getLastExecDate() < lastDate) {
                candidate = process;
                lastDate = process.getLastExecDate();
            }
        }
        return candidate;
    }
}
