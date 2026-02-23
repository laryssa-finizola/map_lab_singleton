//CLASSE SINGLETON

public final class TrianguloEquilatero extends Triangulo {

    private static TrianguloEquilatero instance;
    private final double lado;

    private TrianguloEquilatero(double lado) {
        super(lado, (Math.sqrt(3) / 2) * lado);
        this.lado = lado;
    }

    public static TrianguloEquilatero getInstance(double lado) {
        if (instance == null) {
            instance = new TrianguloEquilatero(lado);
        } else if (Double.compare(instance.lado, lado) != 0) {
            throw new IllegalStateException(
                "Triângulo equilátero já criado com lado " + instance.lado
            );
        }
        return instance;
    }

    @Override
    public String nome() {
        return "Triangulo equilatero";
    }

    public double getLado() {
        return lado;
    }
}