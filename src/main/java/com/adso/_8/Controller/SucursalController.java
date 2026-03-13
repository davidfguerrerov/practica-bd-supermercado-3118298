package com.adso._8.Controller;

import com.adso._8.Entity.SucursalEntity;
import com.adso._8.service.SucursalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping(path = "/sucursales")
public class SucursalController {
  @Autowired
  private SucursalService sucursalService;

  //CREATE - Crear una sucursal nueva
  @PostMapping("/crear")
  public String crearSucursal(@ModelAttribute SucursalEntity sucursalEntity) {
    sucursalService.crearSucursal(sucursalEntity);
    return "redirect:/sucursales";
  }
  //Mostrar formulario nueva sucursal
  @GetMapping("/nueva")
  public String mostrarFormularioNueva(Model model) {
    model.addAttribute("sucursal", new SucursalEntity());
    model.addAttribute("accion", "nueva");
    return "sucursales/formulario";
  }
  //Mostrar formulario editar sucursal
  @GetMapping("/editar/{id}")
  public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
    Optional<SucursalEntity> sucusal = sucursalService.listarSucursal(id);
    if (sucusal.isEmpty()) {
      return "redirect:/sucursales";
    }
    model.addAttribute("sucursal", sucusal.get());
    model.addAttribute("accion", "editar");
    return "sucursales/formulario";
  }


  // READ - Obtener o listar todas las sucursales
  @GetMapping
  public String listarSucursales(Model model) {
    model.addAttribute("sucursales", sucursalService.listarSucursales());
    return "sucursales/lista";
  }

  //Obtener o litar una sucursal id
  @GetMapping("{id}")
  public String listarSucursal(@PathVariable Long id, Model model) {
    Optional<SucursalEntity> sucursal = sucursalService.listarSucursal(id);
    if (sucursal.isEmpty()) {
    return "redirect:/sucursales";
  }
    model.addAttribute("sucursal", sucursal.get());
    return "sucursales/detalle";
  }

  // UPDATE - Actualizar o Editar sucursal existente
    @PostMapping("/editar/{id}")
      public String editarSucursal(@PathVariable Long id, @ModelAttribute SucursalEntity sucursalEntity) {
    sucursalService.editarSucursal(id, sucursalEntity);
    return "redirect:/sucursales";
  }

  //DELETE - Eliminar sucursal existente
  @PostMapping("/eliminar/{id}")
  public String eliminarSucursal(@PathVariable Long id) {
    sucursalService.eliminarSucursal(id);
    return "redirect:/sucursales";
  }
}


