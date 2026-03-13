package com.adso._8.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table (name = "tbl_sucursal")
public class SucursalEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id_sucursal", unique = true, nullable = false)
  private Long id;

  @Column(name = "nombre_sucursal", nullable = false)
  private String nombre;

  @Column(name = "direccion_sucursal")
  private String direccion;



}
