// OneSignalNotificador.java
public class OneSignalNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[OneSignal] Enviando notificación push a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[OneSignal] Verificando conexión...");
        return true;
    }
}
