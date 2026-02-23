//CLASSE FABRICA DE OBJETOS
public class FabricaFiguras {

    public FabricaFiguras() {
        // construtor publico para permitir instanciacao
    }

    // unico círculo
    public Figura criarCirculoUnico(double raio) {
        return Circulo.getInstance(raio);
    }

    // 3 instancias de triangulos, 1 de cada tipo
    public Figura criarTrianguloEquilatero(double lado) {
        return TrianguloEquilatero.getInstance(lado);
    }

    public Figura criarTrianguloIsosceles(double base, double altura) {
        return TrianguloIsosceles.getInstance(base, altura);
    }

    public Figura criarTrianguloRetangulo(double base, double altura) {
        return TrianguloRetangulo.getInstance(base, altura);
    }

    // inumeros quadrados
    public Figura criarQuadrado(double lado) {
        return new Quadrado(lado);
    }
}