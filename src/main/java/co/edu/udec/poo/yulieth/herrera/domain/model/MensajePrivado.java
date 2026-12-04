package co.edu.udec.poo.yulieth.herrera.domain.model;

import java.time.LocalDateTime;

public class MensajePrivado {
    private String asunto;
    private String cuerpo;
    private LocalDateTime fechaEnvio;
    private boolean notificacionCorreoEnviada;
    private Usuario remitente;
    private Usuario destinatario;

    public MensajePrivado() {
        this.fechaEnvio = LocalDateTime.now();
        this.notificacionCorreoEnviada = true;
    }

    public MensajePrivado(String asunto, String cuerpo, Usuario remitente, Usuario destinatario) {
        this();
        this.asunto = asunto;
        this.cuerpo = cuerpo;
        this.remitente = remitente;
        this.destinatario = destinatario;
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getCuerpo() {
        return cuerpo;
    }

    public void setCuerpo(String cuerpo) {
        this.cuerpo = cuerpo;
    }

    public LocalDateTime getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(LocalDateTime fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public boolean isNotificacionCorreoEnviada() {
        return notificacionCorreoEnviada;
    }

    public void setNotificacionCorreoEnviada(boolean notificacionCorreoEnviada) {
        this.notificacionCorreoEnviada = notificacionCorreoEnviada;
    }

    public Usuario getRemitente() {
        return remitente;
    }

    public void setRemitente(Usuario remitente) {
        this.remitente = remitente;
    }

    public Usuario getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(Usuario destinatario) {
        this.destinatario = destinatario;
    }
}