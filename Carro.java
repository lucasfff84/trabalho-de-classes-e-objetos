public class Carro {
    private String marca;
    private String modelo;
    private int ano;

    
    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    
    public void mostrarInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }

    
    public void ligar() {
        System.out.println("O carro " + marca + " " + modelo + " está ligado!");
    }

    
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }
}


class Main {
    public static void main(String[] args) {
        
        Carro carro1 = new Carro("Toyota", "Corolla", 2020);
        Carro carro2 = new Carro("Honda", "Civic", 2018);

        
        System.out.println("--- Informações Iniciais ---");
        System.out.println("Carro 1:");
        carro1.mostrarInformacoes();
        System.out.println("\nCarro 2:");
        carro2.mostrarInformacoes();

        
        System.out.println("\n--- Alterando atributos do Carro 1 ---");
        carro1.setMarca("Ford");
        carro1.setModelo("Mustang");
        carro1.setAno(2022);

        
        System.out.println("Carro 1 (após modificação):");
        carro1.mostrarInformacoes();

        
        System.out.println("\n--- Ligando os carros ---");
        carro1.ligar();
        carro2.ligar();
    }
}