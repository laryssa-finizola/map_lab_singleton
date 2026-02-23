//CLASSE SINGLETON

public final class TrianguloRetangulo extends Triangulo {
    private static TrianguloRetangulo instance;

    private TrianguloRetangulo(double base, double altura) {
        super(base, altura);
    }

    public static TrianguloRetangulo getInstance(double base, double altura) {
        if (instance == null) {
            instance = new TrianguloRetangulo(base, altura);
        } else if (Double.compare(instance.base, base) != 0 ||
                   Double.compare(instance.altura, altura) != 0) {
            throw new IllegalStateException(
                "Triângulo retângulo já criado com base " + instance.base +
                " e altura " + instance.altura
            );
        }
        return instance;
    }


    @Override
    public String nome() {
        return "Triangulo retangulo";
    }
}