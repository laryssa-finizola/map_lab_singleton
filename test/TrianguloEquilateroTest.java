public class TrianguloEquilateroTest {
    public static void main(String[] args) {
        System.out.println("=== TESTE DA CLASSE TRIANGULO EQUILÁTERO ===");
        
        double lado = 4.0;
        
        try {
            TrianguloEquilatero t1 = TrianguloEquilatero.getInstance(lado);
            TrianguloEquilatero t2 = TrianguloEquilatero.getInstance(lado);

            if (t1 == t2) {
                System.out.println("As instâncias de TrianguloEquilatero são iguais (Singleton verificado).");
            } else {
                System.err.println(" Instâncias diferentes criadas.");
            }

            if ("Triangulo equilatero".equals(t1.nome())) {
                System.out.println(" Nome retornado corretamente.");
            } else {
                System.err.println(" Nome incorreto.");
            }
        } catch (IllegalStateException e) {
             System.err.println("Erro Teste Triangulo Equilatero: " + e.getMessage());
        }
    }
}
