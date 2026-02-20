public abstract class Triangulo implements Figura {
    protected final double base;
    protected final double altura;

    protected Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return (base * altura) / 2.0;
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }
}
