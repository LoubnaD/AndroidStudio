package com.example.appgps;

import java.util.HashMap;

public class CountryData {

    // Códigos de países
    static String[] paises = {"ES","FR","IT","DE","US","BR","AR","JP","CN","MX"};

    // Map con nombres completos
    private static final HashMap<String, String> nombres = new HashMap<>();
    static {
        nombres.put("ES", "España");
        nombres.put("FR", "Francia");
        nombres.put("IT", "Italia");
        nombres.put("DE", "Alemania");
        nombres.put("US", "Estados Unidos");
        nombres.put("BR", "Brasil");
        nombres.put("AR", "Argentina");
        nombres.put("JP", "Japón");
        nombres.put("CN", "China");
        nombres.put("MX", "México");
    }

    // Devuelve un código aleatorio
    public static String getRandom() {
        int index = (int) (Math.random() * paises.length);
        return paises[index];
    }

    // Devuelve nombre del país a partir del código
    public static String getNombre(String codigo) {
        if(codigo == null) return "Desconocido";
        return nombres.getOrDefault(codigo.toUpperCase(), "Desconocido");
    }
}
