package com.tienda.api.service;

import com.tienda.api.dto.ProductoDTO;
import com.tienda.api.exception.ResourceNotFoundException;
import com.tienda.api.model.Producto;
import com.tienda.api.repository.ProductoRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final ModelMapper modelMapper;

    public ProductoService(ProductoRepository productoRepository, ModelMapper modelMapper) {
        this.productoRepository = productoRepository;
        this.modelMapper = modelMapper;
    }

    public List<ProductoDTO> findAll() {
        return productoRepository.findAll().stream()
                .map(producto -> modelMapper.map(producto, ProductoDTO.class))
                .collect(Collectors.toList());
    }

    public ProductoDTO findById(Integer id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));
        return modelMapper.map(producto, ProductoDTO.class);
    }

    public List<ProductoDTO> findByNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre).stream()
                .map(producto -> modelMapper.map(producto, ProductoDTO.class))
                .collect(Collectors.toList());
    }

    public ProductoDTO save(ProductoDTO productoDTO) {
        Producto producto = modelMapper.map(productoDTO, Producto.class);
        return modelMapper.map(productoRepository.save(producto), ProductoDTO.class);
    }

    public ProductoDTO update(Integer id, ProductoDTO productoDTO) {
        // Primero, nos aseguramos de que el producto exista.
        Producto productoExistente = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se puede actualizar. Producto no encontrado con id: " + id));

        // Mapeamos los nuevos datos al objeto existente
        productoExistente.setNombre(productoDTO.getNombre());
        productoExistente.setDetalle(productoDTO.getDetalle());
        productoExistente.setPrecio(productoDTO.getPrecio());

        // Guardamos y devolvemos el DTO actualizado
        return modelMapper.map(productoRepository.save(productoExistente), ProductoDTO.class);
    }

    public void deleteById(Integer id) {
        if (!productoRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se puede eliminar. Producto no encontrado con id: " + id);
        }
        productoRepository.deleteById(id);
    }



}
