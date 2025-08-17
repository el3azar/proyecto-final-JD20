package com.tienda.api.dto;

import lombok.Data;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.Set;

@Data
public class RequestFacturaDTO {
    private String numeroFactura;
    @NotNull(message = "El id del cliente no puede ser nulo")
    private Integer clienteId;

    @NotEmpty(message = "La factura debe tener al menos un detalle de producto")
    @Valid // ¡MUY IMPORTANTE! Le dice a Spring que también valide los objetos DENTRO de esta lista.
    private Set<RequestDetalleFacturaDTO> detalleFacturas;
}
