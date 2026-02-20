public class FabricaFigurasTest {
    public static void main(String[] args) {
        System.out.println("=== TESTE DA CLASSE FABRICA FIGURAS ===");
        
        // Teste 1: Verificar Singleton da Fábrica
        FabricaFiguras f1 = FabricaFiguras.getInstance();
        FabricaFiguras f2 = FabricaFiguras.getInstance();

        if (f1 == f2) {
            System.out.println("A fábrica é Singleton.");
        } else {
            System.err.println("A fábrica está criando múltiplas instâncias.");
        }

        // Teste 2: Verificar criação correta via fábrica
        Circulo c = f1.criarCirculoUnico();
        if (c != null && c == Circulo.getInstance()) {
             System.out.println("Fábrica retornou o Singleton do Círculo corretamente.");
        } else {
             System.err.println(" Fábrica retornou instância incorreta de Círculo.");
        }

        Quadrado q = f1.criarQuadrado(4.0);
        if (q != null && q.getLado() == 4.0) {
             System.out.println("Fábrica criou um Quadrado corretamente.");
        } else {
             System.err.println(" Erro ao criar Quadrado via fábrica.");
        }
    }
}
