package com.tienda.api.dto;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RequestDetalleFacturaDTO {
    @NotNull(message = "El id del producto no puede ser nulo")
    private Integer idProducto;

    @NotNull(message = "La cantidad no puede ser nula")
    @Min(value = 1, message = "La cantidad debe ser como mínimo 1")
    private Integer cantidad;
}
