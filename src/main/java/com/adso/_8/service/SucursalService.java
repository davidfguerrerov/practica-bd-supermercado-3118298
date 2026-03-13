package com.adso._8.service;

import com.adso._8.Entity.SucursalEntity;
import com.adso._8.repository.SucursalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SucursalService {
  @Autowired //Inyectar dependeias al repositorio
  private SucursalRepository sucursalRepository;

  public SucursalEntity crearSucursal(SucursalEntity sucursalEntity) {
    return sucursalRepository.save(sucursalEntity);
  }

  public List<SucursalEntity> listarSucursales() {
    return sucursalRepository.findAll();
  }

  public Optional<SucursalEntity> listarSucursal(Long id) {
    return sucursalRepository.findById(id);
  }

  public SucursalEntity editarSucursal(Long id, SucursalEntity sucursalEntity) {
    sucursalEntity.setId(id);
    return sucursalRepository.save(sucursalEntity);
  }

  public boolean eliminarSucursal(Long id) {
    if (sucursalRepository.existsById(id)) {
      sucursalRepository.deleteById(id);
      return true;
    }
    return false;
  }
}
