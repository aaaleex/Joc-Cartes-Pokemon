import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Entitat> pokemons = new ArrayList<>();
        
        pokemons.add(new Charmander("Charmander", 1, 39));
        pokemons.add(new Bulbasaur("Bulbasaur", 1, 45));
        pokemons.add(new Squirtle("Squirtle", 1, 44));

        System.out.println("--------------\nINICI PARTIDA\n--------------");

        for (int ronda = 1; ronda <= 3; ronda++) {
            int vius = 0;
            for (Entitat e : pokemons) if (e.getPuntsVida() > 0) vius++;
            if (vius <= 1) break;

            System.out.println("\n--- RONDA " + ronda + " ---");

            for (int i = 0; i < pokemons.size(); i++) {
                Entitat atacant = pokemons.get(i);
                if (atacant.getPuntsVida() <= 0) {
                    System.out.println(atacant.getNom() + " està KO i no pot atacar.");
                    continue;
                }

                // Buscar la següent víctima viva
                int j = (i + 1) % pokemons.size();
                boolean trobat = false;
                while (j != i) {
                    Entitat victima = pokemons.get(j);
                    if (victima.getPuntsVida() > 0) {
                        atacant.atacar(victima);
                        trobat = true;
                        break;
                    }
                    j = (j + 1) % pokemons.size();
                }
                if (!trobat) {
                    break;
                }
            }

            // Estat després de la ronda
            System.out.println("\nEstats després de la ronda:");
            for (Entitat e : pokemons) {
                System.out.println(e.getNom() + " - Vida: " + e.getPuntsVida() + " - Nivell: " + e.getNivell());
            }
        }

        System.out.println("\n--- FI DE LA BATALLA ---");
        for (Entitat e : pokemons) {
            if (e.getPuntsVida() > 0) System.out.println(e.getNom() + " és el guanyador amb vida " + e.getPuntsVida() + " i nivell " + e.getNivell());
            else System.out.println(e.getNom() + " està eliminat.");
        }
    }
}
