package com.generaluz.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.generaluz.entity.Mensaje;
import com.generaluz.repository.MensajeRepository;
import java.util.List;

@Service
public class MensajeService {

private final MensajeRepository mensajeRepository;
	
    public MensajeService(MensajeRepository mensajeRepository) {
        this.mensajeRepository = mensajeRepository;
    }
	
    
    //1. AGREGAR MENSAJE 
    @Transactional
    public Mensaje addMensaje(Mensaje mensaje) throws Exception {
        return this.mensajeRepository.save(mensaje);
    }


    // 2. OBTENER TODOS LOS MENSAJES
    @Transactional(readOnly = true)
    public List<Mensaje> obtenerTodosMensajes() {
        return this.mensajeRepository.findAll();
    }

    // 3. ELIMINAR MENSAJE
    @Transactional
    public void eliminarMensaje(int id) {
        this.mensajeRepository.deleteById(id);
    }

    // 4. OBTENER MENSAJE POR ID
    @Transactional(readOnly = true)
    public Mensaje obtenerMensajePorId(int id) {
        return this.mensajeRepository.findById(id).orElse(null);
    }

    // 5. BUSCAR MENSAJES (Por nombre o email)
    @Transactional(readOnly = true)
    public List<Mensaje> buscarMensajes(String texto) {
        return this.mensajeRepository.findByNombreContainingOrEmailContaining(texto, texto);
    }
    
}
