package com.alejandro.commons.dto.pacientes;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Información de un paciente")
public record PacienteResponse(

        @Schema(description = "Identificador único del paciente", example = "1")
        Long id,

        @Schema(description = "Nombre completo del paciente",
                example = "Alejandro García López")
        String nombre,

        @Schema(description = "Edad del paciente", example = "25")
        Short edad,

        @Schema(description = "Peso del paciente", example = "75.5")
        Double peso,

        @Schema(description = "Estatura del paciente", example = "1.75")
        Double estatura,

        @Schema(description = "IMC del paciente", example = "24.65")
        Double imc,

        @Schema(description = "Email del paciente",
                example = "alejandro.mejia@example.com")
        String email,

        @Schema(description = "Número de expediente del paciente",
                example = "5X5X1X2X3X4X5X6X7X8X")
        String numExpediente,

        @Schema(description = "Número telefónico de contacto",
                example = "5512345678")
        String telefono,

        @Schema(description = "Dirección del paciente",
                example = "Avenida Reforma 123")
        String direccion

) {}