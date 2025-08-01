import java.util.Arrays;
import java.util.List;
import java.util.Random;

public abstract class Conta implements IConta{

    private static final List<String> agencias = Arrays.asList("agencia 1","agencia 2") ;

    double saldo;
    String agencia;
    int numero;

    public Conta(int numero) {
        Random random = new Random();
        this.saldo = 0;
        this.agencia = agencias.get(random.nextInt(1));
        this.numero = numero;
    }

    public String getAgencia() {
        return agencia;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

        public int getNumero() {
        return numero;
    }

    

    @Override
    public void depositar(double valor){
        try {
            if(valor <= 0) throw new DepositoErrors();
            this.saldo += valor;
        } catch (DepositoErrors e) {
            System.out.println("Nao foi possivel fazer o deposito");
        }
    }

    @Override
    public void sacar(double valor){
        try {
            if(this.saldo < valor) throw new DepositoErrors();
            this.saldo -= valor;
            System.out.println("Foi retirado "+ valor);
        } catch (DepositoErrors e) {
            System.out.println("Saldo insuficiente para fazer o retiro");
        }
    }

    @Override
    public void transferencia(double valor, IConta contaDestino){
        contaDestino.depositar(valor);
    }

    @Override
    public String toString() {
        return "Agencia=" + getAgencia() + ", Saldo=" + getSaldo() ;
    }



    
}
