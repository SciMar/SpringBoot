package com.sgiciempies.primeraApi.controller;

//SE MAARCA CONTROLLER PARA SABER QUE EL ARCHIVO ES UN CONTROLADOR

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/apisaludos")

public class saludoController {

    @GetMapping("/hola")
    public String holaMundo() {
        return "Hola Mundo!";
    }

    @GetMapping("/holanombre/{nombre}/{edad}")
    public String holaMundoNombre(@PathVariable String nombre,
                                  @PathVariable int edad){
        return "Hola Mundo" + nombre + "Tu edad es:" + edad;
    }
}
