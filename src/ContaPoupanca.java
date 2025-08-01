public class ContaPoupanca extends Conta {

    public ContaPoupanca(int numero){
        super(numero);
    }

    @Override
    public void imprimirExtrato() {
        // TODO Auto-generated method stub
        System.out.println("Conta Poupanca");
        System.out.println("Numero = "+getNumero()+" "+super.toString());
        
    }
    
}
