package com.tienda.api.service;

import com.tienda.api.dto.RequestDetalleFacturaDTO;
import com.tienda.api.dto.RequestFacturaDTO;
import com.tienda.api.dto.ResponseFacturaDTO;
import com.tienda.api.model.Cliente;
import com.tienda.api.model.DetalleFactura;
import com.tienda.api.model.Factura;
import com.tienda.api.model.Producto;
import com.tienda.api.repository.ClienteRepository;
import com.tienda.api.repository.FacturaRepository;
import com.tienda.api.repository.ProductoRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.tienda.api.exception.ResourceNotFoundException;
@Service
public class FacturaService {

    private  final FacturaRepository facturaRepository;
    private final ProductoRepository productoRepository;
    private final ClienteRepository clienteRepository;
    private final ModelMapper modelMapper;


    public FacturaService(FacturaRepository facturaRepository, ProductoRepository productoRepository, ClienteRepository clienteRepository, ModelMapper modelMapper) {
        this.facturaRepository = facturaRepository;
        this.productoRepository = productoRepository;
        this.clienteRepository = clienteRepository; // Añadir
        this.modelMapper = modelMapper;
    }

    public List<ResponseFacturaDTO> findAll() {
        return facturaRepository.findAll().stream()
                .map(factura -> modelMapper.map(factura, ResponseFacturaDTO.class))
                .collect(Collectors.toList());
    }

    public ResponseFacturaDTO findById(Integer id) {
        Factura factura = facturaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con id: " + id));
        return modelMapper.map(factura, ResponseFacturaDTO.class);
    }


    @Transactional
    public ResponseFacturaDTO save(RequestFacturaDTO requestFacturaDTO) {
        Cliente cliente = clienteRepository.findById(requestFacturaDTO.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con id: " + requestFacturaDTO.getClienteId()));

        Factura factura = new Factura();
        factura.setCliente(cliente);
        factura.setNumeroFactura(requestFacturaDTO.getNumeroFactura());

        BigDecimal subtotalFactura = BigDecimal.ZERO;
        Set<DetalleFactura> detalles = new HashSet<>();

        for (RequestDetalleFacturaDTO detalleDTO : requestFacturaDTO.getDetalleFacturas()) {
            Producto producto = productoRepository.findById(detalleDTO.getIdProducto())
                    .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + detalleDTO.getIdProducto()));

            BigDecimal totalProducto = producto.getPrecio().multiply(BigDecimal.valueOf(detalleDTO.getCantidad()));
            subtotalFactura = subtotalFactura.add(totalProducto);

            DetalleFactura detalleFactura = new DetalleFactura();
            detalleFactura.setIdProducto(producto.getId());
            detalleFactura.setPrecio(producto.getPrecio());
            detalleFactura.setCantidad(detalleDTO.getCantidad());
            detalleFactura.setTotal(totalProducto);
            detalleFactura.setFactura(factura);
            detalles.add(detalleFactura);
        }

        factura.setDetalleFacturas(detalles);
        factura.setSubTotal(subtotalFactura);
        factura.setTotal(subtotalFactura.add(subtotalFactura.multiply(BigDecimal.valueOf(factura.getIVA()))));

        Factura savedFactura = facturaRepository.save(factura);
        return modelMapper.map(savedFactura, ResponseFacturaDTO.class);
    }

    public void deleteById(Integer id) {
        if (!facturaRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se puede eliminar. Factura no encontrada con id: " + id);
        }
        facturaRepository.deleteById(id);
    }
}
