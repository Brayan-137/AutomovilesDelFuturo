package co.edu.unisabana.app.modelo;

import java.util.Map;
import java.util.HashMap;

public class Concesionaria {
    Map<String, Auto> autos = new HashMap<>();

    public String agregarAuto(Auto auto) {
        autos.put(auto.id, auto);
        return "Auto agregado: " + auto.obtenerInformacion();
    }

    public String mostrarAutosDisponibles() {
        StringBuilder resultado = new StringBuilder("Autos disponibles:\n");
        for (Auto auto : autos.values()) {
            resultado.append(auto.obtenerInformacion()).append("\n");
        }
        return resultado.toString();
    }

    public void marcarComoVendido(String id) {
        for (Auto auto : autos.values()) {
            if (auto.id.equals(id) && auto.disponible) {
                auto.disponible = false;
                break;
            }
        }
    }
}
