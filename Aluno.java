public class Aluno {
    private String nome;
    private int matricula;
    private double notaAv1;
    private double notaAv2;

    
    public Aluno(String nome, int matricula, double notaAv1, double notaAv2) {
        this.nome = nome;
        this.matricula = matricula;
        this.notaAv1 = notaAv1;
        this.notaAv2 = notaAv2;
    }

    
    public void mostrarDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nota AV1: " + notaAv1);
        System.out.println("Nota AV2: " + notaAv2);
        System.out.println("Média: " + calcularMedia());
        System.out.println("Status: " + (verificarAprovacao() ? "Aprovado" : "Reprovado"));
    }

    
    public double calcularMedia() {
        return (notaAv1 + notaAv2) / 2.0;
    }

    
    public boolean verificarAprovacao() {
        return calcularMedia() >= 7.0;
    }

    
    public void setNotaAv1(double notaAv1) {
        this.notaAv1 = notaAv1;
    }

    public void setNotaAv2(double notaAv2) {
        this.notaAv2 = notaAv2;
    }
}


class Main {
    public static void main(String[] args) {
        
        Aluno aluno1 = new Aluno("João Silva", 12345, 6.5, 8.0);
        Aluno aluno2 = new Aluno("Maria Oliveira", 67890, 5.0, 6.0);

        
        System.out.println("--- Dados Iniciais ---");
        System.out.println("Aluno 1:");
        aluno1.mostrarDados();
        System.out.println("\nAluno 2:");
        aluno2.mostrarDados();

        
        System.out.println("\n--- Atualizando notas do Aluno 1 ---");
        aluno1.setNotaAv1(7.5);
        aluno1.setNotaAv2(9.0);

        
        System.out.println("Aluno 1 (após atualização):");
        aluno1.mostrarDados();

        
        System.out.println("\nVerificação de Aprovação do Aluno 1: " + 
                          (aluno1.verificarAprovacao() ? "Aprovado" : "Reprovado"));
    }
}