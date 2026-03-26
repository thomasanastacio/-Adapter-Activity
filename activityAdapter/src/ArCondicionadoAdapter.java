public class ArCondicionadoAdapter implements ControleUniversal {
    private ArCondicionadoApi arCondicionado;
    private int temperaturaAtual = 22;

    public ArCondicionadoAdapter(ArCondicionadoApi arCondicionado) {
        this.arCondicionado = arCondicionado;
    }

    @Override
    public void ligar() {
        arCondicionado.powerOn();
        arCondicionado.temperatura(temperaturaAtual);
    }

    @Override
    public void desligar() {
        arCondicionado.powerOff();
    }

    @Override
    public void aumentarVolume() {
        temperaturaAtual--;
        arCondicionado.temperatura(temperaturaAtual);
    }

    @Override
    public void diminuirVolume() {
        temperaturaAtual++;
        arCondicionado.temperatura(temperaturaAtual);
    }
}