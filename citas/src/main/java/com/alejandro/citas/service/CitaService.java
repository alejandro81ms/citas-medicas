package com.alejandro.citas.service;

import com.alejandro.citas.dto.CitaRequest;
import com.alejandro.citas.dto.CitasResponse;
import com.alejandro.commons.service.CrudService;

public interface CitaService extends CrudService<CitaRequest, CitasResponse> {
    void actualizarEstadoCita(Long idCita, Long idEstadoCita);
}
