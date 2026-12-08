package com.alejandro.commons.dto.pacientes;

import io.swagger.v3.oas.annotations.media.Schema;

public record DatosPaciente(

        @Schema(description = "Nombre completo del paciente", example = "Christian García López")
        String nombre,

        @Schema(description = "Número de expediente del paciente", example = "1X2X3X4X5X6X7X8X9X0X")
        String numExpediente,

        @Schema(description = "Edad del paciente", example = "18 años")
        String edad,

        @Schema(description = "Peso del paciente", example = "80.5 kg")
        String peso,

        @Schema(description = "Estatura del paciente", example = "1.80 m.")
        String estatura,

        @Schema(description = "IMC del pacient", example = "22.2 Peso normal")
        String imc,

        @Schema(description = "Teléfono del pacente", example = "1234567890")
        String telefono
) {
}
