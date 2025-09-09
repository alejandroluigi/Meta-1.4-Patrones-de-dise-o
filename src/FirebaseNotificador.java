public class FirebaseNotificador implements Notificador {
    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("[Firebase] Enviando notificación push a: " + destinatario);
        System.out.println("Mensaje: " + mensaje);
    }

    @Override
    public boolean verificarConexion() {
        System.out.println("[Firebase] Verificando conexión...");
        return true;
    }
}
