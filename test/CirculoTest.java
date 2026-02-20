public class CirculoTest {
    public static void main(String[] args) {
        System.out.println("=== TESTE DA CLASSE CIRCULO ===");
        
        // Teste 1: Verificar Singleton: verifica se cria apenas 1 instancia
        Circulo c1 = Circulo.getInstance();
        Circulo c2 = Circulo.getInstance();

        if (c1 == c2) {
            System.out.println(" As instâncias de Circulo são iguais (Singleton verificado).");
        } else {
            System.err.println("As instâncias de Circulo são diferentes.");
        }

        // Teste 2: Verificar Nome
        if ("Círculo".equals(c1.nome())) {
            System.out.println("Nome retornado corretamente.");
        } else {
            System.err.println("Nome incorreto: " + c1.nome());
        }

        // Teste 3: Verificar Área
        double raioEsperado = 2.0;
        double areaEsperada = Math.PI * raioEsperado * raioEsperado;
        if (Math.abs(c1.area() - areaEsperada) < 0.0001) {
             System.out.println(" Cálculo da área correto.");
        } else {
             System.err.println("Cálculo da área incorreto: " + c1.area());
        }
    }
}
