//CLASSE SINGLETON
public final class TrianguloRetangulo extends Triangulo {
    private static final TrianguloRetangulo TRIANGULO_RETANGULO = new TrianguloRetangulo();

    private TrianguloRetangulo() {
        super(3.0, 4.0); // formando triangulo com angulo reto
    }

    public static TrianguloRetangulo getInstance() {
        return TRIANGULO_RETANGULO;
    }

    @Override
    public String nome() {
        return "Triangulo retangulo";
    }
}