public class TrianguloRetanguloTest {
    public static void main(String[] args) {
        System.out.println("=== TESTE DA CLASSE TRIANGULO RETÂNGULO ===");
        
        double base = 3.0;
        double altura = 4.0;

        try {
            TrianguloRetangulo t1 = TrianguloRetangulo.getInstance(base, altura);
            TrianguloRetangulo t2 = TrianguloRetangulo.getInstance(base, altura);

            if (t1 == t2) {
                System.out.println(" As instâncias de TrianguloRetangulo são iguais (Singleton verificado).");
            } else {
                System.err.println(" Instâncias diferentes criadas.");
            }

            if ("Triangulo retangulo".equals(t1.nome())) {
                System.out.println(" Nome retornado corretamente.");
            } else {
                System.err.println(" Nome incorreto.");
            }
        } catch (IllegalStateException e) {
             System.err.println("Erro Teste Triangulo Retangulo: " + e.getMessage());
        }
    }
}
