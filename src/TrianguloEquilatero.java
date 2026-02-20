//CLASSE SINGLETON
public final class TrianguloEquilatero extends Triangulo {
    private static final TrianguloEquilatero TRIANGULO_EQUILATERO = new TrianguloEquilatero();

    private TrianguloEquilatero() {
        super(4.0, (Math.sqrt(3) / 2) * 4.0); //calculo da altura do triangulo
    }

    public static TrianguloEquilatero getInstance() {
        return TRIANGULO_EQUILATERO;
    }

    @Override
    public String nome() {
        return "Triangulo equilatero";
    }
}