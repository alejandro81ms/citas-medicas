package com.alejandro.pacientes.service;

import com.alejandro.commons.dto.pacientes.PacienteRequest;
import com.alejandro.commons.dto.pacientes.PacienteResponse;
import com.alejandro.commons.service.CrudService;

public interface PacienteService extends CrudService<PacienteRequest, PacienteResponse> {

    PacienteResponse obtenerPacientePorIdSinEstado(Long id);
}