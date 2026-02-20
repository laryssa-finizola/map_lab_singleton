public class Main {

    public static void main(String[] args) {

        // Verificando funcionamento efetivo do padrão:

        FabricaFiguras fabrica1 = FabricaFiguras.getInstance();
        FabricaFiguras fabrica2 = FabricaFiguras.getInstance();

        System.out.println("A fábrica eh única? " + (fabrica1 == fabrica2));
        System.out.println();

        // círculo unico
        Circulo c1 = fabrica1.criarCirculoUnico();
        Circulo c2 = fabrica1.criarCirculoUnico();

        System.out.println("Existe apenas um circulo? " + (c1 == c2));
        System.out.println();


        Triangulo triangIso1 = fabrica1.criarTrianguloIsoscelesUnico();
        Triangulo triangIso2 = fabrica1.criarTrianguloIsoscelesUnico();

        Triangulo triangEq1 = fabrica1.criarTrianguloEquilateroUnico();
        Triangulo triangEq2 = fabrica1.criarTrianguloEquilateroUnico();

        Triangulo triangRet1 = fabrica1.criarTrianguloRetanguloUnico();
        Triangulo triangRet2 = fabrica1.criarTrianguloRetanguloUnico();

        System.out.println("Isósceles eh único? " + (triangIso1 == triangIso2));
        System.out.println("Equilátero eh único? " + (triangEq1 == triangEq2));
        System.out.println("Retângulo eh único? " + (triangRet1 == triangRet2));
        System.out.println();


        Quadrado q1 = fabrica1.criarQuadrado(2);
        Quadrado q2 = fabrica1.criarQuadrado(2);

        System.out.println("Quadrados são instâncias diferentes? " + (q1 != q2));
        System.out.println("Área do q1: " + q1.area());
        System.out.println("Área do q2: " + q2.area());
    }
}