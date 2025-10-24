public class Mensajeria {
    public void enviarMensaje(String msg) {
        System.out.println("Mensaje: " + msg);
    }

    public void enviarMensaje(String msg, String destinatario) {
        System.out.println("Mensaje a " + destinatario + ": " + msg);
    }
}
