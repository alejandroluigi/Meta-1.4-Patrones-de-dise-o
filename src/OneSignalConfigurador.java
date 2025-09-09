// OneSignalConfigurador.java
public class OneSignalConfigurador implements Configurador {
    private String appId;
    private String apiKey;

    @Override
    public void configurar(String[] parametros) {
        this.appId = parametros[0];
        this.apiKey = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "OneSignal - AppID: " + appId + ", API Key: " + apiKey;
    }
}
