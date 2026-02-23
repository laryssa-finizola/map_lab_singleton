public class Main {

    public static void main(String[] args) {

        FabricaFiguras fabrica = new FabricaFiguras();

        // círculo unico:
        Figura c1 = fabrica.criarCirculoUnico(5);
        Figura c2 = fabrica.criarCirculoUnico(5);

        System.out.println("Existe apenas um circulo? " + (c1 == c2));
        try {
            fabrica.criarCirculoUnico(10);
        } catch (Exception e) {
            System.out.println("Tentou criar outro círculo: " + e.getMessage());
        }

        System.out.println();

        // triangulo:
        Figura triangIso1 = fabrica.criarTrianguloIsosceles(6, 4);
        Figura triangIso2 = fabrica.criarTrianguloIsosceles(6, 4);

        Figura triangEq1 = fabrica.criarTrianguloEquilatero(6);
        Figura triangEq2 = fabrica.criarTrianguloEquilatero(6);

        Figura triangRet1 = fabrica.criarTrianguloRetangulo(3, 4);
        Figura triangRet2 = fabrica.criarTrianguloRetangulo(3, 4);

        System.out.println("Isósceles eh único? " + (triangIso1 == triangIso2));
        System.out.println("Equilátero eh único? " + (triangEq1 == triangEq2));
        System.out.println("Retângulo eh único? " + (triangRet1 == triangRet2));

        try {
            fabrica.criarTrianguloEquilatero(7);
        } catch (Exception e) {
            System.out.println("Tentou criar outro equilátero: " + e.getMessage());
        }

        System.out.println();

        // quadrados:
        Figura q1 = fabrica.criarQuadrado(2);
        Figura q2 = fabrica.criarQuadrado(2);

        System.out.println("Quadrados são instâncias diferentes? " + (q1 != q2));
        System.out.println("Área do q1: " + q1.area());
        System.out.println("Área do q2: " + q2.area());
    }
}