class ContaBancaria {
    private String numeroConta;
    private String titular;
    private double saldo;

    
    public ContaBancaria(String numeroConta, String titular, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso!");
        } else {
            System.out.println("Valor de depósito inválido!");
        }
    }

    
    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado com sucesso!");
        } else {
            System.out.println("Saque inválido! Verifique o valor ou saldo insuficiente.");
        }
    }

    
    public void consultarSaldo() {
        System.out.println("Saldo atual da conta " + numeroConta + " (Titular: " + titular + "): R$" + saldo);
    }
}


Public class Main {
    public static void main(String[] args) {
        
        ContaBancaria conta1 = new ContaBancaria("1234-5", "João Silva", 1000.0);
        ContaBancaria conta2 = new ContaBancaria("6789-0", "Maria Oliveira", 500.0);

        
        System.out.println("--- Operações na Conta 1 ---");
        conta1.consultarSaldo();
        conta1.depositar(200.0);
        conta1.consultarSaldo();
        conta1.sacar(150.0);
        conta1.consultarSaldo();
        conta1.sacar(2000.0); 

        
        System.out.println("\n--- Operações na Conta 2 ---");
        conta2.consultarSaldo();
        conta2.depositar(300.0);
        conta2.consultarSaldo();
        conta2.sacar(100.0);
        conta2.consultarSaldo();
    }
}