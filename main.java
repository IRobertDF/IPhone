public class main {
    public static void main(String[] args) {

        IPhone iphone = new IPhone();

        // Teste Reprodutor Musical
        iphone.selecionarMusica();
        iphone.tocar();
        iphone.pausar();

        // Teste Aparelho Telefônico
        iphone.ligar();
        iphone.atender();
        iphone.iniciarCorreioVoz();

        // Teste Navegador na Internet
        iphone.exibirPagina();
        iphone.adicionarNovaAba();
        iphone.atualizarPagina();
    }
}
