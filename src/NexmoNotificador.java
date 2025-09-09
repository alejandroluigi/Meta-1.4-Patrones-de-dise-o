// NexmoNotificador.java
public class NexmoNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Nexmo] Enviando SMS a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Nexmo] Verificando conexión API...");
        return true;
    }
}
