// NexmoFactory.java
public class NexmoFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new NexmoNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new NexmoConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new NexmoPlantilla();
    }
}
