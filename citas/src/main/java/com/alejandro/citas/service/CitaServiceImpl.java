package com.alejandro.citas.service;

import com.alejandro.citas.dto.CitaRequest;
import com.alejandro.citas.dto.CitasResponse;
import com.alejandro.citas.entity.Cita;
import com.alejandro.citas.enums.EstadoCita;
import com.alejandro.citas.mapper.CitaMapper;
import com.alejandro.citas.repository.CitaRepository;
import com.alejandro.commons.enums.EstadoRegistro;
import com.alejandro.commons.exceptions.RecursoNoEncontradoException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class CitaServiceImpl implements CitaService{

    private final CitaRepository citaRepository;
    private final CitaMapper citaMapper;

    @Override
    public List<CitasResponse> listar() {

        log.info("Listando todas las citas activas");
        return citaRepository.findAllByEstadoRegistro(EstadoRegistro.ACTIVO).stream()
                .map(cita -> citaMapper.entidadAResponse(
                        cita,
                        null,
                        null
                )).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CitasResponse obtenerPorId(Long id) {

         return citaMapper.entidadAResponse(obtenerCitaOException(id));
    }

    @Override
    public CitasResponse registrar(CitaRequest request) {
        log.info("Registrando nueva cita...");
        Cita cita = citaMapper.requestAEntidad(request);
        citaRepository.saveAndFlush(cita);

        log.info("Cita Registrada");

        return citaMapper.entidadAResponse(cita, null, null);
    }

    @Override
    public CitasResponse actualizar(CitaRequest request, Long id) {
        Cita cita = obtenerCitaOException(id);

        log.info("Actualizando cita con id: {}", id);

        cita.actualizar(
                request.idPaciente(),
                request.idMedico(),
                request.fechaCita(),
                request.sintomas());

        return citaMapper.entidadAResponse(cita, null, null);
    }

    @Override
    public void actualizarEstadoCita(Long idCita, Long idEstadoCita) {

        Cita cita = obtenerCitaOException(idCita);

        log.info("Actualizando cita con id: {}", idCita);

        cita.actualizarEstadoCita(
                EstadoCita.obtenerEstadoCitaPorCodigo(idEstadoCita));

        citaRepository.saveAndFlush(cita);

        log.info("Estado de la cita con id {} actualizado", idCita);
    }


    @Override
    public void eliminar(Long id) {
        Cita cita = obtenerCitaOException(id);

        log.info("Eliminando cita con id: {}", id);

        cita.eliminar();
        citaRepository.saveAndFlush(cita);

        log.info("Cita con id {} ha sido marcada como eliminada", id);
    }

    private Cita obtenerCitaOException(Long id){
        log.info("Buscando cita con id:{}", id);

        return citaRepository.findById(id).orElseThrow(() ->
                new RecursoNoEncontradoException(
                        "Cita no encontrada con id: " + id));
    }


}
