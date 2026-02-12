package com.alura.consumoAPI.service;

public interface IConvierteDatos {
    <T> T obtenerDatos (String json,Class<T> clase);
}
