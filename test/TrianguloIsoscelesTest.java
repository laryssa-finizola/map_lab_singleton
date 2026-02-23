public class TrianguloIsoscelesTest {
    public static void main(String[] args) {
        System.out.println("=== TESTE DA CLASSE TRIANGULO ISÓSCELES ===");
        
        double base = 6.0;
        double altura = 4.0;

        try {
            // Teste 1: Verificar Singleton
            TrianguloIsosceles t1 = TrianguloIsosceles.getInstance(base, altura);
            TrianguloIsosceles t2 = TrianguloIsosceles.getInstance(base, altura);

            if (t1 == t2) {
                System.out.println(" As instâncias de TrianguloIsosceles são iguais (Singleton verificado).");
            } else {
                System.err.println(" Instâncias diferentes criadas.");
            }

            // Teste 2: Verificar Nome
            if ("Triangulo isosceles".equals(t1.nome())) {
                System.out.println(" Nome retornado corretamente.");
            } else {
                System.err.println(" Nome incorreto.");
            }
        } catch (IllegalStateException e) {
             System.err.println("Erro Teste Triangulo Isosceles: " + e.getMessage());
        }
    }
}
