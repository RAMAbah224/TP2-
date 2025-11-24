import java.util.ArrayDeque;
import java.util.Queue;

// Classe qui représente un programme (P1, P2, P3)
class Programme {
    String nom;
    String[] instructions;
    int pc = 0;          // Index de la prochaine instruction
    boolean termine = false;

    Programme(String nom, String[] instructions) {
        this.nom = nom;
        this.instructions = instructions;
    }

    boolean estTermine() {
        return termine || pc >= instructions.length;
    }
}

// Classe principale : le nom DOIT être tp2 car ton fichier s'appelle tp2.java
public class tp2 {

    public static void main(String[] args) {

        // --- Définition des programmes P1, P2, P3 ---

        String[] p1Code = {
                "x = 1",
                "y = 2",
                "z = (x + y) + 2",
                "FIN"
        };
        Programme p1 = new Programme("P1", p1Code);

        String[] p2Code = {
                "H = 4",
                "K = 8",
                "T = H",
                "H = K",
                "FIN"
        };
        Programme p2 = new Programme("P2", p2Code);

        String[] p3Code = {
                "I = 0",
                "J = 0",
                "Tant que I < 3",
                "J = I + 5",
                "FIN"
        };
        Programme p3 = new Programme("P3", p3Code);

        // --- File des programmes prêts ---
        Queue<Programme> file = new ArrayDeque<>();
        file.add(p1);
        file.add(p2);
        file.add(p3);

        int tempsMs = 0; // temps simulé en millisecondes

        System.out.println("=== Début de la simulation ===\n");

        // Tant qu'il reste au moins un programme à exécuter
        while (!file.isEmpty()) {
            Programme courant = file.poll(); // programme en tête de file

            System.out.println("Temps " + tempsMs + " ms : " + courant.nom + " a le processeur");

            int instrExecutees = 0;

            // Quantum : au plus 2 instructions par ms
            while (instrExecutees < 2 && !courant.estTermine()) {
                String instr = courant.instructions[courant.pc];
                System.out.println("   " + courant.nom + " -> " + instr);

                courant.pc++;
                instrExecutees++;

                // Si on rencontre FIN, on marque le programme comme terminé
                if (instr.trim().equalsIgnoreCase("FIN")) {
                    courant.termine = true;
                }
            }

            // Si le programme est terminé, on ne le remet pas dans la file
            if (courant.estTermine()) {
                System.out.println("   >>> " + courant.nom + " est terminé à t = "
                        + (tempsMs + 1) + " ms\n");
            } else {
                // Sinon, on le remet à la fin de la file
                file.add(courant);
                System.out.println("   " + courant.nom + " n'est pas terminé, retour en file\n");
            }

            tempsMs++; // ms suivante
        }

        System.out.println("=== Fin de la simulation ===");
    }
}
