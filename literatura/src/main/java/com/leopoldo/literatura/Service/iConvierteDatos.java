package com.leopoldo.literatura.Service;

public interface iConvierteDatos {
    <T> T obtenerDatos(String json, Class<T> clase);
}
