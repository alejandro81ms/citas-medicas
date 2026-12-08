package com.alejandro.medicos.service;

import com.alejandro.commons.dto.medicos.MedicoRequest;
import com.alejandro.commons.dto.medicos.MedicoResponse;
import com.alejandro.commons.service.CrudService;
import org.hibernate.dialect.unique.CreateTableUniqueDelegate;

public interface MedicoService extends CrudService<MedicoRequest, MedicoResponse> {
    MedicoResponse obtenerMedicoPorIdSinEstado(Long id);

    void actualizarDisponibilidadMedico(Long idMedico, Long idDespinibilidad);
}
