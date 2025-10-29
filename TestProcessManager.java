public class TestProcessManager {
    public static void main ( String [] args ) {
        
        // Création de 3 processus finis
        FiniteProcess p1 = new FiniteProcess("p1", 5);
        FiniteProcess p2 = new FiniteProcess("p2", 7);
        FiniteProcess p3 = new FiniteProcess("p3", 4);

        // Création du gestionnaire de processus (avec RoundRobin et BasicQuantumExec)
        ProcessManager processManager = new ProcessManager () ;

        // Ajout de p1 dans la liste
        processManager . add ( p1 ); // affiche "p1 new"
        processManager . execQuantum (1) ; // affiche "0: p1"
        
        // Ajout de p2 et exécution de 2 quanta
        processManager . add ( p2 ); // affiche "p2 new"
        processManager . execQuantum (2) ; // affiche "1: p2" puis "2: p1"
        
        // Ajout de p3 et blocage de p1
        processManager . add ( p3 ); // affiche "p3 new"
        p1 . handleSignal (" block "); // affiche "p1 blocked "
        
        // Exécution de 3 quanta
        processManager . execQuantum (3) ; // affiche "3: p3", "4: p2", "5: p3"
        
        
        // Déblocage de p1
        p1 . handleSignal (" unblock "); // affiche "p1 unblocked "
        
        // Exécution de 10 quanta pour finir le scénario
        processManager . execQuantum (10);//affiche "6: p1", "7: p2", "8: p3", "9: p1", etc
    }
}