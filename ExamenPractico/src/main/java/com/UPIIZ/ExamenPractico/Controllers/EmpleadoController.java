package com.UPIIZ.ExamenPractico.Controllers;

import com.UPIIZ.ExamenPractico.Empleado;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class EmpleadoController {

    List<Empleado> empleados = new ArrayList<>(List.of(
            new Empleado(1, "Ana Lopez", "Desarrolladora", 25000.0, "2023-05-12"),
            new Empleado(2, "Ana Lopez", "Desarrolladora", 25000.0, "2023-05-12"),
            new Empleado(3, "Ana Lopez", "Desarrolladora", 25000.0, "2023-05-12"),
            new Empleado(4, "Ana Lopez", "Desarrolladora", 25000.0, "2023-05-12")
    ));

    @GetMapping("/lista")
    public String mostrarLista(Model model)
    {
        model.addAttribute("listaDeEmpleados",empleados);
        return "Lista";
    }

    @GetMapping("/edit/{id}")
    public String mostrarEditar(@PathVariable("id") Integer id, Model model)
    {
        Empleado empleadoEditar = empleados.stream()
                .filter(emp -> emp.id().equals(id))
                .findFirst()
                .orElse(null);
        
        model.addAttribute("empleado", empleadoEditar);
        return "Editar";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarEmpleado(@PathVariable("id") Integer id)
    {
        empleados.removeIf(emp -> emp.id().equals(id));

        return "redirect:/lista";
    }

    @GetMapping("/crear")
    public String mostrarCrear()
    {
        return "Crear";
    }

    @PostMapping("/guardarNuevo")
    public String GuardarNuevoEmpleado(Empleado nuevoEmpleado)
    {
        empleados.add(nuevoEmpleado);
        return "redirect:/lista";
    }

    @PostMapping("/guardarEdicion")
    public String guardarEdicionEmpleado(Empleado empleadoEditado)
    {
        empleados.removeIf(emp -> emp.id().equals(empleadoEditado.id()));
        empleados.add(empleadoEditado);
        return "redirect:/lista";
    }


}
