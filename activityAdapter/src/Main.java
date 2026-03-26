public class Main {
    public static void main(String[] args) {

        TvSamsungApi tvSamsung = new TvSamsungApi();
        TvLgApi tvLg = new TvLgApi();

        ControleUniversal samsungAdapter = new SamsungAdapter(tvSamsung);
        ControleUniversal lgAdapter = new LgAdapter(tvLg);

        MiRemoteApp remote = new MiRemoteApp(samsungAdapter);

        remote.ligar();
        remote.aumentarVolume();
        System.out.println("[Mi Remote] Pronto! Assistindo...");
        remote.desligar();
        remote.diminuirVolume();
        System.out.println("[Mi Remote] Encerrado.");

        System.out.println();

        remote.controlar(lgAdapter);
        remote.ligar();
        remote.aumentarVolume();
        System.out.println("[Mi Remote] Pronto! Assistindo...");
        remote.desligar();
        remote.diminuirVolume();
        System.out.println("[Mi Remote] Encerrado.");
    }
}