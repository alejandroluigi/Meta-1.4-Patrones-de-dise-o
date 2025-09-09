public class Main {
    public static void main(String[] args) {
        // === EMAIL - SendGrid ===
        ejecutarDemo("email", "sendgrid", new String[]{"SG-123456", "miempresa.com"});

        // === EMAIL - MailChimp ===
        ejecutarDemo("email", "mailchimp", new String[]{"MC-987654", "lista-clientes"});

        // === SMS - Twilio ===
        ejecutarDemo("sms", "twilio", new String[]{"SID12345", "TOKEN67890"});

        // === SMS - Nexmo ===
        ejecutarDemo("sms", "nexmo", new String[]{"NEXMO_KEY123", "NEXMO_SECRET456"});

        // === PUSH - Firebase ===
        ejecutarDemo("push", "firebase", new String[]{"FIREBASE_SERVER_KEY"});

        // === PUSH - OneSignal ===
        ejecutarDemo("push", "onesignal", new String[]{"APP_ID_123", "API_KEY_456"});
    }

    private static void ejecutarDemo(String plataforma, String proveedor, String[] configuracion) {
        System.out.println("\n========================================");
        System.out.println(" DEMO: " + plataforma.toUpperCase() + " - " + proveedor.toUpperCase());
        System.out.println("========================================");

        NotificacionFactory factory = obtenerFactory(plataforma, proveedor);
        SistemaNotificaciones sistema = new SistemaNotificaciones(factory);
        sistema.inicializar();

        // Configuración específica del proveedor
        sistema.configurarSistema(configuracion);

        System.out.println("\n=== Probando Plantilla ===");
        sistema.probarPlantilla("Su pedido ha sido enviado");

        System.out.println("\n=== Enviando Notificación ===");
        sistema.enviarNotificacion("cliente@email.com",
                "Su orden #1234 está lista");
    }

    private static NotificacionFactory obtenerFactory(String plataforma, String proveedor) {
        switch (plataforma + "-" + proveedor) {
            case "email-sendgrid":
                return new SendGridFactory();
            case "email-mailchimp":
                return new MailChimpFactory();
            case "sms-twilio":
                return new TwilioFactory();
            case "sms-nexmo":
                return new NexmoFactory();
            case "push-firebase":
                return new FirebaseFactory();
            case "push-onesignal":
                return new OneSignalFactory();
            default:
                throw new IllegalArgumentException("Combinación no soportada: " + plataforma + "-" + proveedor);
        }
    }
}

