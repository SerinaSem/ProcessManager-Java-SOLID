public class TestProcessManager {

    public static void main(String[] args) {

        Process p1 = new FiniteProcess("p1", 5);
        Process p2 = new FiniteProcess("p2", 7);
        Process p3 = new FiniteProcess("p3", 4);

        ProcessManager processmanager = new ProcessManager();

        processmanager.add(p1);
        processmanager.execQuantum(1);
        processmanager.add(p2);
        processmanager.execQuantum(2);
        processmanager.add(p3);
        p1.block();
        processmanager.execQuantum(3);
        p1.unblock();
        processmanager.execQuantum(10);
    }
}
