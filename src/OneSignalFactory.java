// OneSignalFactory.java
public class OneSignalFactory implements NotificacionFactory {
    @Override
    public Notificador crearNotificador() {
        return new OneSignalNotificador();
    }

    @Override
    public Configurador crearConfigurador() {
        return new OneSignalConfigurador();
    }

    @Override
    public Plantilla crearPlantilla() {
        return new OneSignalPlantilla();
    }
}
