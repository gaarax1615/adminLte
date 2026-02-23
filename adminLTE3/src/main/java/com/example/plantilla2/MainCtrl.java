package com.example.plantilla2; // Asegúrate de que este paquete coincida con el tuyo

import org.springframework.ui.Model;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainCtrl {

    @GetMapping("/")
    public String raiz(Model model) {
        
       
        Usuario usuario = new Usuario("Samuel Gomez", "a367652@uach.mx");
        model.addAttribute("usuario", usuario);

        
        List<Materia> lista = new ArrayList<>();
        lista.add(new Materia("Matemáticas"));
        lista.add(new Materia("Física"));
        lista.add(new Materia("Química"));
        lista.add(new Materia("Biología"));
        lista.add(new Materia("Español"));
        lista.add(new Materia("Historia"));
        model.addAttribute("lista", lista);
        
        
        List<Maestro> maestros = new ArrayList<>();
        maestros.add(new Maestro("Juan Pérez"));
        maestros.add(new Maestro("María López"));
        maestros.add(new Maestro("Carlos Ruiz"));
        maestros.add(new Maestro("Ana Martínez"));
        maestros.add(new Maestro("Pedro Sánchez"));
        maestros.add(new Maestro("Soy el mencho"));
        model.addAttribute("maestros", maestros); 
        
        
        List<Facultad> facultades = new ArrayList<>();
        facultades.add(new Facultad("Ingeniería"));
        facultades.add(new Facultad("Contaduría y Administración"));
        facultades.add(new Facultad("Derecho"));
        facultades.add(new Facultad("Medicina"));
        facultades.add(new Facultad("Enfermería y Nutriología"));
        facultades.add(new Facultad("Filosofía y Letras"));
        facultades.add(new Facultad("Ciencias Agrotecnológicas"));
        facultades.add(new Facultad("Ciencias Químicas"));
        facultades.add(new Facultad("Economía Internacional"));
        model.addAttribute("facultades", facultades);
        
        
        List<Ciudad> ciudades = new ArrayList<>();
        ciudades.add(new Ciudad("Chihuahua"));
        ciudades.add(new Ciudad("Juárez"));
        ciudades.add(new Ciudad("Cuauhtémoc"));
        ciudades.add(new Ciudad("Delicias"));
        ciudades.add(new Ciudad("Hidalgo del Parral"));
        ciudades.add(new Ciudad("Camargo"));
        ciudades.add(new Ciudad("Nuevo Casas Grandes"));
        ciudades.add(new Ciudad("Ojinaga"));
        model.addAttribute("ciudades", ciudades);
        
        return "index";
    }
}