public class FabricaFigurasTest {
    public static void main(String[] args) {
        System.out.println("=== TESTE DA CLASSE FABRICA FIGURAS ===");
        
        // Teste 1: Verificar que a Fábrica NÃO é Singleton (instancias diferentes)
        FabricaFiguras f1 = new FabricaFiguras();
        FabricaFiguras f2 = new FabricaFiguras();

        if (f1 != f2) {
            System.out.println("A fábrica não é Singleton (correto).");
        } else {
            System.err.println("A fábrica está retornando a mesma instância.");
        }

        // Teste 2: Verificar criação correta via fábrica
        // Nota: Circulo.getInstance(2.0) deve ser chamado com cuidado pois é singleton
        try {
            Figura c = f1.criarCirculoUnico(2.0);
            if (c != null && c == Circulo.getInstance(2.0)) {
                System.out.println("Fábrica retornou o Singleton do Círculo corretamente.");
            } else {
                System.err.println("Fábrica retornou instância incorreta de Círculo.");
            }
        } catch (IllegalStateException e) {
            System.out.println("Nota: Circulo já estava instanciado com outro raio.");
        }

        Figura qFig = f1.criarQuadrado(4.0);
        if (qFig instanceof Quadrado) {
             Quadrado q = (Quadrado) qFig;
             if (q.getLado() == 4.0) {
                  System.out.println("Fábrica criou um Quadrado corretamente.");
             } else {
                  System.err.println("Erro ao criar Quadrado via fábrica (lado incorreto).");
             }
        } else {
             System.err.println("Fábrica não retornou um Quadrado.");
        }
    }
}
