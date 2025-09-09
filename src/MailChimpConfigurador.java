// MailChimpConfigurador.java
public class MailChimpConfigurador implements Configurador {
    private String apiKey;
    private String lista;

    @Override
    public void configurar(String[] parametros) {
        this.apiKey = parametros[0];
        this.lista = parametros[1];
    }

    @Override
    public String obtenerConfiguracion() {
        return "MailChimp - API Key: " + apiKey + ", Lista: " + lista;
    }
}
