public abstract class Entitat {
    private String nom;
    private int nivell;
    private int puntsVida;

    public Entitat(String nom, int nivell, int puntsVida) {
        this.nom = nom;
        this.nivell = nivell;
        this.puntsVida = puntsVida;
    }

    public String getNom() { return nom; }
    
    public int getPuntsVida() { return puntsVida; }
    public void setPuntsVida(int v) { 
        this.puntsVida = (v < 0) ? 0 : v; // Si la vida baixa de 0 es queda en 0
    }

    // Mètode rebre dany
    public void rebreDany(int quantitat) {
        setPuntsVida(this.puntsVida - quantitat);
        System.out.println(getNom() + " ha rebut " + quantitat + " de dany. Vida: " + getPuntsVida());
        if (getPuntsVida() <= 0) {
            System.out.println(getNom() + " ha quedat KO.");
        }
    }

    public int getNivell() { return nivell; }

    // Pujar nivell
    public void pujarNivell() {
        this.nivell++;
        System.out.println(getNom() + " ha pujat al nivell " + getNivell() + "!");
        // Puja vida quan puja de nivell
        setPuntsVida(getPuntsVida() + 10);
        onLevelUp();
    }

    // Crida a la subclasse per ajustar estadístiques específiques
    protected abstract void onLevelUp();

    public abstract void atacar(Entitat objectiu); // Atacar demana un objectiu
}