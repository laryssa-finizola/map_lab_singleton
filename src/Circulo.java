
// CLASSE SINGLETON
public final class Circulo implements Figura {

    private static final Circulo CIRCULO = new Circulo();
    private final double raio;

    private Circulo() {
        // se quiser pode alterar o raio
        this.raio = 2.0;
    }

    public static Circulo getInstance() {
        return CIRCULO;
    }


    @Override
    public String nome() {
        return "Círculo";
    }


    @Override
    public double area() {
        return Math.PI * raio * raio;
    }

    public double getRaio() {
        return raio;
    }
}
