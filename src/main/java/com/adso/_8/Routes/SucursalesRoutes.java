package com.adso._8.Routes;

import com.adso._8.Entity.SucursalEntity;
import com.adso._8.service.SucursalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.PublicKey;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api/sucursales")
public class SucursalesRoutes {
    @Autowired
    private SucursalService sucursalService;

    // CREATE - Crear nueva surcursal - POST
    @PostMapping
    public SucursalEntity crearSucursal (
            @RequestBody SucursalEntity sucursalEntity) {
        sucursalService.crearSucursal((sucursalEntity));
        return sucursalEntity;
    }

    // READ - Listar/Obtener todas las sucursales - GET
    @GetMapping
    public List<SucursalEntity> listarSucursales() {
        return sucursalService.listarSucursales();
    }

    // READ - Listar/Obtener una sucursal por ID - GET
    @GetMapping("/{sucursalId}")
    public Optional<SucursalEntity> listarSucursal(@PathVariable("sucursalId") Long sucursalId) {
        return sucursalService.listarSucursal(sucursalId);
    }

    // UPDATE - Actualziar Sucursal existente
    @PutMapping("/{sucursalId}")
    public SucursalEntity editarSucursal(@PathVariable Long sucursalId,
        @RequestBody SucursalEntity sucursalEntity) {
        sucursalService.editarSucursal(sucursalId, sucursalEntity);
        return sucursalEntity;
    }

    // DELETE - Borrar una sucursal existente - DELETE
    @DeleteMapping("/{sucursalId}")
    public void eliminarSucursal(@PathVariable ("sucursalId") Long sucursalId) {
        sucursalService.eliminarSucursal(sucursalId);
    }
}
