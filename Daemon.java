public class Daemon extends Process {

    public Daemon(String name) {
        super(name);
    }

    @Override
    public boolean IsOver() {
        return false; // Un démon ne s'arrête jamais
    }

    @Override
    public String toString() {
        return super.toString() ;
    }
}
