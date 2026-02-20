
//CLASSE SINGLETON
public final class TrianguloIsosceles extends Triangulo {

    private static final TrianguloIsosceles TRIANGULO_ISOSCELES = new TrianguloIsosceles();

    private TrianguloIsosceles() {
        super(6.0, 4.0); //pode ser alterado
    }

    public static TrianguloIsosceles getInstance() {
        return TRIANGULO_ISOSCELES;
    }

    @Override
    public String nome() {
        return "Triangulo isosceles";
    }
}