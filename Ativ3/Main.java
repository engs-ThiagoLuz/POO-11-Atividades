
interface Imprimivel {
    void imprimir();
}

class Relatorio implements Imprimivel {
    private String titulo;
    private String autor;

    public Relatorio(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    @Override
    public void imprimir() {
        System.out.println("Gerando relatório...");
        System.out.println("Título: " + this.titulo);
        System.out.println("Autor: " + this.autor);
        System.out.println("--------");
    }
}

class Recibo implements Imprimivel {
    private double valor;
    private String data;

    public Recibo(double valor, String data) {
        this.valor = valor;
        this.data = data;
    }

    @Override
    public void imprimir() {
        System.out.println("Comprovante de pagamento:");
        System.out.println("Valor: R$ " + String.format("%.2f", this.valor));
        System.out.println("Data: " + this.data);
        System.out.println("--------");
    }
}

public class Main {
    public static void main(String[] args) {
        
        Imprimivel doc1 = new Relatorio("Vendas de Abril", "Departamento Financeiro");
        Imprimivel doc2 = new Recibo(1500.00, "29/04/2026");

        System.out.println("Iniciando fila de impressão...\n");
        
        doc1.imprimir();
        doc2.imprimir();

        System.out.println("Fila de impressão finalizada.");
    }
}