//CLASSE FABRICA DE OBJETOS
public final class FabricaFiguras {

    private static final FabricaFiguras FABRICA = new FabricaFiguras();

    private FabricaFiguras() {
        // construtor privado, ou seja, nao eh possivel dar o new
    }

    public static FabricaFiguras getInstance() {
        return FABRICA;
    }

    // unico círculo
    public Circulo criarCirculoUnico() {
        return Circulo.getInstance();
    }

    // 3 instancias de triangulos, 1 de cada tipo
    public TrianguloIsosceles criarTrianguloIsoscelesUnico() {
        return TrianguloIsosceles.getInstance();
    }

    public TrianguloEquilatero criarTrianguloEquilateroUnico() {
        return TrianguloEquilatero.getInstance();
    }

    public TrianguloRetangulo criarTrianguloRetanguloUnico() {
        return TrianguloRetangulo.getInstance();
    }

    // inumeros quadrados
    public Quadrado criarQuadrado(double lado) {
        return new Quadrado(lado);
    }
}