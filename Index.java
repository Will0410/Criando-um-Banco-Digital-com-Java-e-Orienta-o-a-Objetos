// Classe principal do banco
public class Banco {
    private String nome;
    private List<Cliente> clientes;
    
    // métodos para adicionar clientes, listar contas, etc.
}

// Classe Cliente
public class Cliente {
    private String nome;
    private String cpf;
    private List<Conta> contas;
    
    // métodos para criar conta, consultar saldo, etc.
}

// Classe abstrata Conta
public abstract class Conta {
    protected int numero;
    protected double saldo;
    protected Cliente titular;
    
    public abstract void sacar(double valor);
    public abstract void depositar(double valor);
    
    // getters e setters
}

// Classe ContaCorrente
public class ContaCorrente extends Conta {
    private double limite;
    
    @Override
    public void sacar(double valor) {
        // lógica de saque considerando limite
    }
    
    @Override
    public void depositar(double valor) {
        // lógica de depósito
    }
}

// Classe ContaPoupanca
public class ContaPoupanca extends Conta {
    private double rendimento;
    
    @Override
    public void sacar(double valor) {
        // lógica de saque
    }
    
    @Override
    public void depositar(double valor) {
        // lógica de depósito
    }
}
