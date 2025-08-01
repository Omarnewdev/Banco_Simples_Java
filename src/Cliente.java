
import java.util.ArrayList;
import java.util.List;

public class Cliente{
    private static int numeroCuentas = 0;
    
    //Atributos
    private List<IConta> contas;
    private final String nome;
    private final String CPF;

    public Cliente(String nome, String CPF) {
        this.nome = nome;
        this.CPF = CPF;
        contas = new ArrayList<>();
    }

    public String getCPF() {
        return CPF;
    }

    public String getNome() {
        return nome;
    }

    public void criarContaPoupanca(){
        contas.add(new ContaPoupanca(numeroCuentas++));
    }

    public void criarContaCorrente(){
        contas.add(new ContaCorrente(numeroCuentas++));
    }

    public IConta selecionarConta(int i){
        return contas.get(i);
    }

    public void mostrarTodasAsContas(){
        System.out.println("Extrato de "+this.getNome());
        for(IConta c: this.contas){
            c.imprimirExtrato();
        }
        System.out.println();
    }

    public int quantidadeDeContas(){
        return this.contas.size();
    }

    public void ingresarDinheiro(int numeroConta, double valor){
        try {
            if(numeroConta <= 0 || numeroConta > this.quantidadeDeContas()) throw new DepositoErrors();
            this.selecionarConta(numeroConta).depositar(valor);
        } catch (DepositoErrors e) {
            System.out.println("Essa conta náo existe!!!");
        }
    }
    

    public void retirarDinheiro(int numeroConta, double valor){
        try {
            if(numeroConta <= 0 || numeroConta > this.quantidadeDeContas()) throw new DepositoErrors();
            this.selecionarConta(numeroConta).sacar(valor);
        } catch (DepositoErrors e) {
            System.out.println("Essa conta náo existe!!!");
        }
    }

    public void transferirDinheiro(IConta contaDepositante, IConta contaParaDepositar,double valor){
        try {
            if(valor <= 0) throw new DepositoErrors();
            contaDepositante.sacar(valor);
            contaParaDepositar.depositar(valor);
        } catch (DepositoErrors e) {
            System.out.println("Ocorreu algum erro");
        }
    }
    

    
}
