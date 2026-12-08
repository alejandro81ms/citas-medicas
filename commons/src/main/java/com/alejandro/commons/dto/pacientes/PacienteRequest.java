package com.alejandro.commons.dto.pacientes;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Datos necesarios para registrar o actualizar un paciente")
public record PacienteRequest(

        @Schema(description = "Nombre del paciente", example = "Alejandro")
        @NotBlank(message = "El nombre es requerido")
        @Size(min = 1, max = 50, message = "El nombre debe tener entre 1 y 50 caracteres")
        String nombre,

        @Schema(description = "Apellido paterno del paciente", example = "García")
        @NotBlank(message = "El apellido paterno es requerido")
        @Size(min = 1, max = 50, message = "El apellido paterno debe tener entre 1 y 50 caracteres")
        String apellidoPaterno,

        @Schema(description = "Apellido materno del paciente", example = "López")
        @NotBlank(message = "El apellido materno es requerido")
        @Size(min = 1, max = 50, message = "El apellido materno debe tener entre 1 y 50 caracteres")
        String apellidoMaterno,

        @Schema(description = "Edad del paciente. Debe estar entre 1 y 100 años.",
                example = "25", minimum = "1", maximum = "100")
        @NotNull(message = "La edad es requerida")
        @Min(value = 1, message = "La edad mínima es de 1 año")
        @Max(value = 100, message = "La edad máxima es de 100 años")
        Short edad,

        @Schema(description = "Peso del paciente en kilogramos",
                example = "75.5", minimum = "0.1", maximum = "200")
        @NotNull(message = "El peso es requerido")
        Double peso,

        @Schema(description = "Estatura del paciente en metros",
                example = "1.75", minimum = "1.0", maximum = "2.0")
        @NotNull(message = "La estatura es requerida")
        Double estatura,

        @Schema(description = "Correo electrónico del paciente",
                example = "alejandro.garcia@example.com")
        @NotBlank(message = "El email es requerido")
        @Size(min = 1, max = 100, message = "El email debe tener entre 1 y 100 caracteres")
        @Email(message = "El email debe tener el formato correcto (correo@dominio)")
        String email,

        @Schema(description = "Número telefónico de contacto. Debe contener exactamente 10 dígitos.",
                example = "5512345678", pattern = "^[0-9]{10}$")
        @NotBlank(message = "El teléfono es requerido")
        @Pattern(regexp = "^[0-9]{10}$", message = "El teléfono debe contener solo 10 dígitos numéricos")
        String telefono,

        @Schema(description = "Dirección del paciente",
                example = "Avenida Reforma 123")
        @NotBlank(message = "La dirección es requerida")
        @Size(min = 1, max = 150, message = "La dirección debe tener entre 1 y 150 caracteres")
        String direccion

) {}