package com.Hotel.services;

import jakarta.mail.MessagingException;

public interface CorreoService {
    
    //Envía un correo a un destinatario
    public void enviarCorreoHtml(String para, String asunto, String mensaje)
            throws MessagingException;
}
