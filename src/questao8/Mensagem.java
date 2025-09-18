package questao8;

import java.util.List;

public class Mensagem {
    public void enviar(String texto) {
        System.out.println("Enviando: " + texto);
    }

    public void enviar(String texto, String destinatario) {
        System.out.println("Enviando para " + destinatario + ": " + texto);
    }

    public void enviar(String texto, List<String> destinatarios) {
        System.out.println("Enviando para " + destinatarios.size() + " destinatários: " + texto);
    }
}
