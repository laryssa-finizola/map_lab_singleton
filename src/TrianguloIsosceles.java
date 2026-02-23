//CLASSE SINGLETON


public final class TrianguloIsosceles extends Triangulo {

    private static TrianguloIsosceles instance;

    private TrianguloIsosceles(double base, double altura) {
        super(base, altura);
    }

    public static TrianguloIsosceles getInstance(double base, double altura) {
        if (instance == null) {
            instance = new TrianguloIsosceles(base, altura);
        } else if (Double.compare(instance.base, base) != 0 ||
                   Double.compare(instance.altura, altura) != 0) {
            throw new IllegalStateException(
                "Triângulo isósceles já criado com base " + instance.base +
                " e altura " + instance.altura
            );
        }
        return instance;
    }
    
    @Override
    public String nome() {
        return "Triangulo isosceles";
    }
}