package com.demo.testim.models;

public record DatosViaje(
    String fechaIda,
    String fechaRegreso,
    int adultos,
    int ninos,
    int precioMaximo,
    String destino,
    String codigoPromocional,
    DatosPersonales datosPersonales,
    String archivoPath
) {}
