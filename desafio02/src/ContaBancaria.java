public class ContaBancaria {

    private String titular;
    private int conta;
    private double saldo;

    public ContaBancaria(String titular, int conta) {
        this.titular = titular;
        this.conta = conta;
        this.saldo = 0.0;
        System.out.println("Conta criada para: " + titular + " || Numero da conta: " + conta);
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.printf("Depositando R$ %.2f\n", valor);
        } else {
            System.out.println("Valor inválido. Retorne a operação.");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.printf("Sacando R$ %.2f\n", valor);
        } else {
            System.out.println("Saldo insuficiente!");
            System.out.println("=====================");
        }
    }

    public void exibirSaldo() {
        System.out.printf("Valor do saldo R$ %.2f\n", saldo);
    }

    public String getTitular() {
        return titular;
    }

    public int getConta() {
        return conta;
    }

    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Marcus Sandes", 2502);
        conta.depositar(5000);
        conta.sacar(5500); // testando a regra de negócio com o saque > saldo
        conta.exibirSaldo();
        conta.sacar(1500);
        conta.exibirSaldo();
    }
}

