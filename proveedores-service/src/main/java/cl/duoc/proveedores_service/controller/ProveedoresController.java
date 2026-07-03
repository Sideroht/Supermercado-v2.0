package cl.duoc.proveedores_service.controller;

import cl.duoc.proveedores_service.dto.ProveedorDTO;
import cl.duoc.proveedores_service.model.Proveedor;
import cl.duoc.proveedores_service.service.ProveedoresService;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.*;
import io.swagger.v3.oas.annotations.responses.*;
import io.swagger.v3.oas.annotations.tags.*;

@RestController
@RequestMapping("/api/proveedores")
@Tag(name = "Proveedores",
        description = "Gestión de proveedores del supermercado :D")
public class ProveedoresController {

    @Autowired
    private ProveedoresService proveedorService;

    @Operation(
            summary = "Listar proveedores",
            description = "Obtiene todos los proveedores registrados en el sistema"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista obtenida correctamente",
            content = @Content(mediaType = "application/json",
                    array = @ArraySchema(schema = @Schema(implementation = Proveedor.class)))
    )
    @ApiResponse(
            responseCode = "500",
            description = "Error interno del servidor",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
    )

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(proveedorService.findAll());
    }

    @GetMapping("/{id}")
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Proveedor encontrado",
                    content = @Content(schema = @Schema(implementation = Proveedor.class))
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Proveedor no encontrado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @Operation(summary = "Buscar proveedor por ID")
    public ResponseEntity<Proveedor> buscarPorId(
            @Parameter(description = "ID del proveedor", example = "1")
            @PathVariable Long id) {
        return ResponseEntity.ok(proveedorService.findById(id));
    }
//-------------------------------------------------------------- (me pierdo si no lo hago asi :c
    @PostMapping
    @Operation(
            summary = "Registrar proveedor",
            description = "Crea un nuevo proveedor en el sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Proveedor creado correctamente",
                    content = @Content(schema = @Schema(implementation = Proveedor.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos inválidos",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })

    public ResponseEntity<?> registrar(@Valid @RequestBody Proveedor p) {
        return new ResponseEntity<>(proveedorService.save(p), HttpStatus.CREATED);
    }

    //--------------------------------------------------------------
    @Operation(
            summary = "Actualizar proveedor",
            description = "Actualiza un proveedor existente"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Proveedor actualizado"),
            @ApiResponse(responseCode = "404", description = "Proveedor no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Proveedor> actualizar(
            @Parameter(description = "ID del proveedor", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody Proveedor p) {
        return ResponseEntity.ok(proveedorService.update(id, p));
    }
    //----------------------------------------

    @Operation(
            summary = "Eliminar proveedor",
            description = "Elimina un proveedor del sistema"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Proveedor no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(
            @PathVariable Long id) {
        proveedorService.delete(id);
        return ResponseEntity.noContent().build();
    }
    //----------------------------------------

    @Operation(
            summary = "Listar proveedores DTO",
            description = "Obtiene proveedores en formato DTO"
    )

    @GetMapping("/dto")
    public ResponseEntity<?> listarDTO() {
        return ResponseEntity.ok(proveedorService.findDTOList());
    }

    //----------------------------------------
    @GetMapping("/listado/{id}")
    @Operation(
            summary = "Buscar proveedor DTO por ID"
    )
    public ResponseEntity<?> buscarDTO(@PathVariable Long id) {
        return ResponseEntity.ok(proveedorService.findDTO(id));
    }
    //----------------------------------------
    @GetMapping("/reportes/nombre")
    @Operation(summary = "Filtrar por nombre")
    public ResponseEntity<?> proveedoresPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(proveedorService.proveedoresPorNombre(nombre));
    }
    //----------------------------------------
    @GetMapping("/reportes/contacto")
    @Operation(summary = "Filtrar por contacto")
    public ResponseEntity<?> proveedoresPorContacto(@RequestParam String contacto) {
        return ResponseEntity.ok(proveedorService.proveedoresPorContacto(contacto));
    }
    //----------------------------------------
    @GetMapping("/reportes/telefono")
    @Operation(summary = "Filtrar por teléfono")
    public ResponseEntity<?> proveedoresPorTelefono(@RequestParam String telefono) {
        return ResponseEntity.ok(proveedorService.proveedoresPorTelefono(telefono));
    }
    //----------------------------------------
    @GetMapping("/reportes/inicial")
    @Operation(summary = "Filtrar por inicial")
    public ResponseEntity<?> proveedoresPorInicial(@RequestParam String letra) {
        return ResponseEntity.ok(proveedorService.proveedoresPorInicial(letra));
    }
    //----------------------------------------
    @GetMapping("/reportes/combinado")
    @Operation(summary = "Filtro combinado")
    public ResponseEntity<?> proveedoresCombinado(@RequestParam String nombre, @RequestParam String direccion) {
        return ResponseEntity.ok(proveedorService.proveedoresCombinado(nombre, direccion));
    }
}