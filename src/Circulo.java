// CLASSE SINGLETON

public final class Circulo implements Figura {

    private static Circulo instance;
    private final double raio;

    private Circulo(double raio) {
        if (raio <= 0) {
            throw new IllegalArgumentException("o raio deve ser > 0");
        }
        this.raio = raio;
    }

    public static Circulo getInstance(double raio) {
        if (instance == null) {
            instance = new Circulo(raio);
        } else if (Double.compare(instance.raio, raio) != 0) {
            throw new IllegalStateException(
                "o circulo já foi criado com raio " + instance.raio
            );
        }
        return instance;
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
