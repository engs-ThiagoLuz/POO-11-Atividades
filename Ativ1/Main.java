

interface FormaGeometrica {
    double calcularArea();
}

class Quadrado implements FormaGeometrica {
    private double lado;

    public Quadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }
}

class Circulo implements FormaGeometrica {
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * (raio * raio);
    }
}

public class Main {
    public static void main(String[] args) {
        FormaGeometrica quadrado = new Quadrado(5.0);
        FormaGeometrica circulo = new Circulo(3.0);

        System.out.println("Cálculo de Áreas");
        System.out.println("Área do Quadrado (lado 5): " + quadrado.calcularArea());

        System.out.printf("Área do Círculo (raio 3): %.2f\n", circulo.calcularArea());
        
    }
}