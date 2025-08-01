public class ContaCorrente extends Conta{

    
    public ContaCorrente(int numero){
        super(numero);
    }

    @Override
    public void imprimirExtrato() {
        // TODO Auto-generated method stub
        System.out.println("Conta Corrente:");
        System.out.println("Numero = "+getNumero()+" "+super.toString());
    }
    
}
