package com.alejandro.pacientes.service;

import com.alejandro.commons.dto.pacientes.PacienteRequest;
import com.alejandro.commons.dto.pacientes.PacienteResponse;
import com.alejandro.commons.enums.EstadoRegistro;
import com.alejandro.commons.exceptions.ConflictoException;
import com.alejandro.commons.exceptions.RecursoNoEncontradoException;
import com.alejandro.commons.exceptions.ServicioNoDisponibleException;
import com.alejandro.pacientes.client.CitaClient;
import com.alejandro.pacientes.entity.Paciente;
import com.alejandro.pacientes.mapper.PacienteMapper;
import com.alejandro.pacientes.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class PacienteServiceImpl implements PacienteService {

    private final PacienteRepository pacienteRepository;

    private final PacienteMapper pacienteMapper;

    private final CitaClient citaClient;


    @Override
    @Transactional(readOnly = true)
    public List<PacienteResponse> listar() {

        log.info("Listando todos los pacientes activos");

        return pacienteRepository
                .findByEstadoRegistro(EstadoRegistro.ACTIVO)
                .stream()
                .map(pacienteMapper::entidadAResponse)
                .toList();
    }


    @Override
    @Transactional(readOnly = true)
    public PacienteResponse obtenerPorId(Long id) {

        return pacienteMapper.entidadAResponse(
                obtenerPacienteActivoPorId(id));
    }


    @Override
    @Transactional(readOnly = true)
    public PacienteResponse obtenerPacientePorIdSinEstado(Long id) {

        log.info("Buscando paciente sin estado con id: {}", id);

        return pacienteMapper.entidadAResponse(
                pacienteRepository.findById(id).orElseThrow(
                        () -> new RecursoNoEncontradoException(
                                "Paciente sin estado no encontrado con id: " + id)
                ));
    }


    @Override
    public PacienteResponse registrar(PacienteRequest request) {

        log.info("Registrando nuevo paciente");

        validarDatosUnicos(request);

        Paciente paciente = pacienteMapper.requestAEntidad(request);

        paciente = pacienteRepository.saveAndFlush(paciente);

        log.info("Paciente registrado correctamente con id: {}", paciente.getId());

        return pacienteMapper.entidadAResponse(paciente);
    }


    @Override
    public PacienteResponse actualizar(PacienteRequest request, Long id) {

        Paciente paciente = obtenerPacienteActivoPorId(id);

        validarCitasActivas(id);

        validarCambiosUnicos(request, id);

        log.info("Actualizando paciente activo con id: {}", id);

        paciente.actualizar(
                request.nombre(),
                request.apellidoPaterno(),
                request.apellidoMaterno(),
                request.edad(),
                request.peso(),
                request.estatura(),
                request.email(),
                request.telefono(),
                request.direccion());

        log.info("Paciente con id: {} actualizado", id);

        return pacienteMapper.entidadAResponse(paciente);
    }


    @Override
    public void eliminar(Long id) {

        Paciente paciente = obtenerPacienteActivoPorId(id);

        validarCitasActivas(id);

        log.info("Eliminando el paciente activo con id: {}", id);

        paciente.eliminar();

        pacienteRepository.saveAndFlush(paciente);

        log.info("Paciente activo con id: {} eliminado", id);
    }


    private Paciente obtenerPacienteActivoPorId(Long id) {

        log.info("Buscando paciente activo con id: {}", id);

        return pacienteRepository
                .findByIdAndEstadoRegistro(id, EstadoRegistro.ACTIVO)
                .orElseThrow(
                        () -> new RecursoNoEncontradoException(
                                "Paciente activo no encontrado con id: " + id));
    }


    private void validarDatosUnicos(PacienteRequest request) {

        log.info("Validando email único...");

        if (pacienteRepository.existsByEmailIgnoreCaseAndEstadoRegistro(
                request.email().trim(), EstadoRegistro.ACTIVO))
            throw new ConflictoException(
                    "Ya existe un paciente activo registrado con el email "
                            + request.email());


        log.info("Validando teléfono único...");

        if (pacienteRepository.existsByTelefonoAndEstadoRegistro(
                request.telefono().trim(), EstadoRegistro.ACTIVO))
            throw new ConflictoException(
                    "Ya existe un paciente activo registrado con el teléfono "
                            + request.telefono());
    }


    private void validarCambiosUnicos(PacienteRequest request, Long id) {

        log.info("Validando cambio en email único...");

        if (pacienteRepository.existsByEmailIgnoreCaseAndEstadoRegistroAndIdNot(
                request.email().trim(), EstadoRegistro.ACTIVO, id))
            throw new ConflictoException(
                    "Ya existe un paciente activo registrado con el email "
                            + request.email());


        log.info("Validando cambio en teléfono único...");

        if (pacienteRepository.existsByTelefonoAndEstadoRegistroAndIdNot(
                request.telefono().trim(), EstadoRegistro.ACTIVO, id))
            throw new ConflictoException(
                    "Ya existe un paciente activo registrado con el teléfono "
                            + request.telefono());
    }


    private void validarCitasActivas(Long id) {

        log.info("Validando citas activas del paciente con id: {}", id);

        Boolean tieneCitasActivas = citaClient.tieneCitasActivas(id);

        if (tieneCitasActivas == null)
            throw new ServicioNoDisponibleException(
                    "No fue posible verificar las citas del paciente");

        if (tieneCitasActivas)
            throw new ConflictoException(
                    "El paciente no puede actualizarse o eliminarse porque "
                            + "tiene citas confirmadas o en curso");
    }
}