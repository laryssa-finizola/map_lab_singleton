public class QuadradoTest {
    public static void main(String[] args) {
        System.out.println("=== TESTE DA CLASSE QUADRADO ===");
        
        // Teste 1: Verificar Criação e Estado
        double ladoTeste = 5.0;
        Quadrado q1 = new Quadrado(ladoTeste);
        
        if (q1.getLado() == ladoTeste) {
             System.out.println(" Lado do quadrado inicializado corretamente.");
        } else {
             System.err.println(" Lado incorreto.");
        }

        // Teste 2: Verificar Instâncias Diferentes (NÃO É Singleton)
        Quadrado q2 = new Quadrado(ladoTeste);
        if (q1 != q2) {
            System.out.println("Quadrados diferentes são objetos diferentes na memória.");
        } else {
             System.err.println("As instâncias de Quadrado são iguais (não deveria ser Singleton).");
        }

        // Teste 3: Verificar Área
        double areaEsperada = ladoTeste * ladoTeste;
        if (Math.abs(q1.area() - areaEsperada) < 0.0001) {
             System.out.println("Cálculo da área do quadrado correto.");
        } else {
             System.err.println("Área incorreta.");
        }

        // Teste 4: Regra de Negócio (Lado <= 0)
        try {
            new Quadrado(-1);
            System.err.println("Deveria ter lançado exceção para lado negativo.");
        } catch (IllegalArgumentException e) {
             System.out.println("Lançou exceção para lado inválido corretamente.");
        }
    }
}
