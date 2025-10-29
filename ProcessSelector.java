import java.util.*;

public interface ProcessSelector {
    Process selectNext(ArrayList<Process> processes);
}
