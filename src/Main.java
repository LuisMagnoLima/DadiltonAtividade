public class Main {
        public static void main(String[] args) {

            Poligono triangulo = new Triangulo(23, 7);
            Poligono quadrado = new Quadrado(6);

            // Usando polimorfismo para calcular áreas
            System.out.println("A área dessa desgraça chamada Triângulo: " + triangulo.calculaArea());
            System.out.println("A área dessa desgraça chamada Quadrado: " + quadrado.calculaArea());
        }
    }
// O código está de acordo tanto com a POO que na qual utilizei o conceito de encapsulamento, polimorfismo
//Herança e açgumas boas práticas.