public class Main {

    public static void main(String[] args) {
        Cliente venilton = new Cliente();
        venilton.setNome("Venilton");

        Cliente joao = new Cliente();
        joao.setNome("Joao");

        IConta cc = new ContaCorrente(venilton);
        IConta poupanca = new ContaPoupanca(joao);

        cc.depositar(100);
        System.out.println("Depósito de R$100.00 na conta corrente.");

        cc.transferir(50, poupanca);
        System.out.println("Transferência de R$50.00 da conta corrente para a poupança.");
        System.out.println("------------------------------------");

        cc.imprimirExtrato();
        System.out.println("------------------------------------");
        poupanca.imprimirExtrato();
    }
}