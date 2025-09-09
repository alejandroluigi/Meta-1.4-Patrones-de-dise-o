// MailChimpPlantilla.java
public class MailChimpPlantilla implements Plantilla {
    private String estilo = "normal";

    @Override
    public String aplicarPlantilla(String mensaje) {
        return "[MailChimp-" + estilo.toUpperCase() + "] " + mensaje;
    }

    @Override
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
}
