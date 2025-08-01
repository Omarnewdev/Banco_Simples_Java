public class App {
    public static void main(String[] args) throws Exception {
        Cliente juan = new Cliente("Juan", "9845715646");
        Cliente mario = new Cliente("Mario","89978986566");
        juan.criarContaCorrente();

        //juan.mostrarTodasAsContas();
        juan.criarContaPoupanca();
        //juan.mostrarTodasAsContas();

        juan.ingresarDinheiro(1, 200);
        juan.retirarDinheiro(1, 1000);
        juan.mostrarTodasAsContas();
        System.out.println();
        System.out.println();
        mario.criarContaCorrente();
        juan.transferirDinheiro(juan.selecionarConta(1), mario.selecionarConta(0), 100);

        juan.mostrarTodasAsContas();
        mario.mostrarTodasAsContas();
    }
}
