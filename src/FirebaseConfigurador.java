public class FirebaseConfigurador implements Configurador {
    private String serverKey;

    @Override
    public void configurar(String[] parametros) {
        this.serverKey = parametros[0];
    }

    @Override
    public String obtenerConfiguracion() {
        return "Firebase - ServerKey: " + serverKey;
    }
}
