public class Daemon extends Process {
    
    public Daemon(String name) {
        super(name);
    }
        
    // Un démon ne se termine jamais
    @Override
    public boolean isOver() {
        return false;
    }
}
