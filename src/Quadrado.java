class Quadrado extends Poligono {
    private double lado;

    public Quadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calculaArea() {
        area = (lado * lado);
        return area;
    }
}

