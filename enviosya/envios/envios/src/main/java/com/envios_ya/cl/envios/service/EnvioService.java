package com.envios_ya.cl.envios.service;

import com.envios_ya.cl.envios.client.PaqueteClient;
import com.envios_ya.cl.envios.client.UsuarioClient;
import com.envios_ya.cl.envios.dto.EnvioRequestDTO;
import com.envios_ya.cl.envios.dto.EnvioResponseDTO;
import com.envios_ya.cl.envios.dto.external.PaqueteResponseDTO;
import com.envios_ya.cl.envios.dto.external.UsuarioResponseDTO;
import com.envios_ya.cl.envios.model.Envio;
import com.envios_ya.cl.envios.repository.EnvioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;

@Service
@Transactional
public class EnvioService {

    @Autowired
    private EnvioRepository envioRepository;

    @Autowired
    private UsuarioClient usuarioClient;

    @Autowired
    private PaqueteClient paqueteClient;

    public EnvioResponseDTO crearEnvio(EnvioRequestDTO dto) {

        //(Puerto 8080)
        UsuarioResponseDTO usuarioRemoto = null;
        try {
            usuarioRemoto = usuarioClient.obtenerUsuarioPorId(dto.getIdUsuario());
        } catch (Exception e) {
            throw new RuntimeException("Error de comunicación: El Usuario con ID " + dto.getIdUsuario() + " no existe o el servicio no responde.");
        }

        // (Puerto 8081)
        PaqueteResponseDTO paqueteRemoto = null;
        try {
            paqueteRemoto = paqueteClient.obtenerPaquetePorId(dto.getIdPaquete());
        } catch (Exception e) {
            throw new RuntimeException("Error de comunicación: El Paquete con ID " + dto.getIdPaquete() + " no existe o el servicio no responde.");
        }

        Envio nuevoEnvio = new Envio();
        nuevoEnvio.setIdUsuario(dto.getIdUsuario());
        nuevoEnvio.setIdPaquete(dto.getIdPaquete());
        nuevoEnvio.setDireccionOrigen(dto.getDireccionOrigen());
        nuevoEnvio.setDireccionDestino(dto.getDireccionDestino());
        nuevoEnvio.setEstado("PENDIENTE");
        nuevoEnvio.setFechaEnvio(LocalDateTime.now());

        Envio envioGuardado = envioRepository.save(nuevoEnvio);

        EnvioResponseDTO respuesta = new EnvioResponseDTO();
        respuesta.setIdEnvio(envioGuardado.getId());
        respuesta.setEstado(envioGuardado.getEstado());
        respuesta.setDireccionOrigen(envioGuardado.getDireccionOrigen());
        respuesta.setDireccionDestino(envioGuardado.getDireccionDestino());
        respuesta.setFechaEnvio(envioGuardado.getFechaEnvio());

        respuesta.setClienteNombre(usuarioRemoto.getNombre() + " " + usuarioRemoto.getApellido());
        respuesta.setClienteRut(usuarioRemoto.getRun());
        respuesta.setPaqueteCodigoSeguimiento(paqueteRemoto.getCodigoSeguimiento());
        respuesta.setPaqueteContenido(paqueteRemoto.getContenido());

        return respuesta;
    }

    public EnvioResponseDTO obtenerDetalleEnvio(Integer id) {
        Envio envio = envioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Envío no encontrado con ID: " + id));

        UsuarioResponseDTO usuarioRemoto = usuarioClient.obtenerUsuarioPorId(envio.getIdUsuario());
        PaqueteResponseDTO paqueteRemoto = paqueteClient.obtenerPaquetePorId(envio.getIdPaquete());

        EnvioResponseDTO respuesta = new EnvioResponseDTO();
        respuesta.setIdEnvio(envio.getId());
        respuesta.setEstado(envio.getEstado());
        respuesta.setDireccionOrigen(envio.getDireccionOrigen());
        respuesta.setDireccionDestino(envio.getDireccionDestino());
        respuesta.setFechaEnvio(envio.getFechaEnvio());
        respuesta.setClienteNombre(usuarioRemoto.getNombre() + " " + usuarioRemoto.getApellido());
        respuesta.setClienteRut(usuarioRemoto.getRun());
        respuesta.setPaqueteCodigoSeguimiento(paqueteRemoto.getCodigoSeguimiento());
        respuesta.setPaqueteContenido(paqueteRemoto.getContenido());

        return respuesta;
    }
}