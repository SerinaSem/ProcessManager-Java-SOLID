public class BasicQuantumExec implements QuantumExec {

    @Override
    public void execQuantum(ProcessManager processManager, int nbQuantum) {
        for (int i = 0; i < nbQuantum; i++) {
            Process running = processManager.selectNext();

            if (running != null) {
                running.execQuantum(processManager.getDate());

                if (running.IsOver())
                    processManager.remove(running);
            }

            processManager.setDate(processManager.getDate() + 1);
        }
    }
}
