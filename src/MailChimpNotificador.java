// MailChimpNotificador.java
public class MailChimpNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[MailChimp] Enviando correo a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[MailChimp] Verificando conexión API...");
        return true;
    }
}
