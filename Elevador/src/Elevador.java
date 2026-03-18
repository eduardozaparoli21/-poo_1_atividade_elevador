public class Elevador {
    private int andarAtual;
    private final int totalAndares;
    private boolean portaAberta;

    public Elevador() {
        this.totalAndares = 20; // 0 a 20 = 21 andares
        this.andarAtual = 0;
        this.portaAberta = false;
    }

    public void abrirPorta() {
        this.portaAberta = true;
        System.out.println("Porta aberta.");
    }

    public void fecharPorta() {
        this.portaAberta = false;
        System.out.println("Porta fechada.");
    }

    public void irPara(int andarDesejado) {

        System.out.println("Elevador parado no andar: " + andarAtual);
        abrirPorta();

        if (andarDesejado < 0 || andarDesejado > totalAndares) {
            System.out.println("ERRO: O andar " + andarDesejado + " não existe.");
            return;
        }

        fecharPorta();

        System.out.println("Indo para o andar: " + andarDesejado);

        while (andarAtual != andarDesejado) {
            if (andarAtual < andarDesejado) {
                andarAtual++;
            } else {
                andarAtual--;
            }
            System.out.println("Passando pelo andar: " + andarAtual);
        }
    }

    public void imprimirStatus() {
        System.out.println("Andar Atual: " + andarAtual);
        System.out.println("Porta:       " + (portaAberta ? "Aberta" : "Fechada"));
    }

}