class Triangulo extends Poligono {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calculaArea() {
        area = (base * altura) / 2;
        return area;
    }
}
