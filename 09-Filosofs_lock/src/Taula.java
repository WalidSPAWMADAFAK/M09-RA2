public class Taula {
    private final Filosof[] comensals;
    private final Forquilla[] forquilles;

    public Taula(int numFilosofs) {
        this.comensals = new Filosof[numFilosofs];
        this.forquilles = new Forquilla[numFilosofs];

        for (int i = 0; i < numFilosofs; i++) {
            forquilles[i] = new Forquilla(i);
        }

        for (int i = 0; i < numFilosofs; i++) {
            Forquilla esquerra = forquilles[i];
            Forquilla dreta = forquilles[(i + 1) % numFilosofs];
            comensals[i] = new Filosof("Fil" + i, esquerra, dreta);
        }
    }

    public Filosof[] getComensals() {
        return comensals;
    }

    public Forquilla[] getForquilles() {
        return forquilles;
    }

    public void showTaula() {
        for (Filosof f : comensals) {
            System.out.println(
                "Comensal:" + f.getName() +
                " esq:" + f.getForquillaEsquerra().getNum() +
                " dret:" + f.getForquillaDreta().getNum()
            );
        }
        System.out.println("--------------------------------");
    }

    public void cridarATaula() {
        for (Filosof f : comensals) {
            f.start();
        }
    }
}
