// PARA MULTIPLAS INSTANCIAS DE QUADRADO

public final class Quadrado implements Figura {

    private final double lado;

    public Quadrado(double lado) {
        if (lado <= 0) throw new IllegalArgumentException("lado deve ser maior que 0");
        this.lado = lado;
    }

    @Override
    public String nome() {
        return "Quadrado";
    }
    @Override
    public double area() {
        return lado * lado;
    }

    public double getLado() {
        return lado;
    }
}