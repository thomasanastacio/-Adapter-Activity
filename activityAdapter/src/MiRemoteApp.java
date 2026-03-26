public class MiRemoteApp {
    private ControleUniversal dispositivo;

    public MiRemoteApp(ControleUniversal dispositivo) {
        this.dispositivo = dispositivo;
    }

    public void controlar(ControleUniversal dispositivo) {
        this.dispositivo = dispositivo;
    }

    public void ligar() {
        dispositivo.ligar();
        System.out.println("[Mi Remote] Pronto! Assistindo...");
    }

    public void desligar() {
        dispositivo.desligar();
        System.out.println("[Mi Remote] Encerrado.");
    }

    public void aumentarVolume() {
        dispositivo.aumentarVolume();
    }

    public void diminuirVolume() {
        dispositivo.diminuirVolume();
    }
}