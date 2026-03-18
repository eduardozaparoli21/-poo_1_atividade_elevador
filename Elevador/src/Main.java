public class Main {
    public static void main(String[] args) {
        Elevador meuElevador = new Elevador();

        meuElevador.fecharPorta();
        meuElevador.irPara(20);

        meuElevador.fecharPorta();
        meuElevador.irPara(10);

        meuElevador.imprimirStatus();
    }
}