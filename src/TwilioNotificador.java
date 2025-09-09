public class TwilioNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Twilio] Enviando SMS a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Twilio] Verificando conexión API...");
        return true; // simula conexión exitosa
    }
}
