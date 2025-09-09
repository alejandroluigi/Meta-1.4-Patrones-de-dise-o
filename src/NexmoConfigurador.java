// NexmoConfigurador.java
public class NexmoConfigurador implements Configurador {
    private String apiKey;
    private String apiSecret;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.apiSecret = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "Nexmo - API Key: " + apiKey + ", Secret: " + apiSecret;
    }
}
