

package com.tienda.service;
import jakarta.mail.MessagingException;

public interface CorreoService {
    public void enviarCorreoHtml(
            String para, //Para
            String asunto, //Titulo
            String contenidoHtml) //body
            throws MessagingException; //NO puede 
}
