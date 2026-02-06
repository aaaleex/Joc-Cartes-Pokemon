public class Squirtle extends Entitat {
    public Squirtle(String nom, int nivell, int vida) {
        super(nom, nivell, vida);
    }
    private int dany = 22;

    @Override
    public void atacar(Entitat objectiu) {
        if (objectiu.getPuntsVida() <= 0) {
            System.out.println(getNom() + " intenta atacar pero " + objectiu.getNom() + " ya está KO.");
            return;
        }
        System.out.println(getNom() + " ataca a " + objectiu.getNom() + " i fa " + dany + " de dany.");
        objectiu.rebreDany(dany);
        if (objectiu.getPuntsVida() == 0) {
            pujarNivell();
        }
    }

    @Override
    protected void onLevelUp() {
        dany += 4;
        System.out.println(getNom() + " incrementa el seu atac a " + dany + ".");
    }
}