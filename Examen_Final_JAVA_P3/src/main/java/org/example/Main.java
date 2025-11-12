package org.example;

import java.time.LocalDate;

import org.example.DTO.Curso;

import org.example.Repositories.CursoDAO;
import org.example.Services.CursoService;


public class Main {

    public static void main(String[] args) {


        CursoService cursoService = new CursoService(new CursoDAO());


        try {
            Curso nuevoCurso = new Curso( "Programación II", 2024, 30);
            cursoService.CrearCurso(nuevoCurso);
            System.out.println("Curso creado con éxito");

        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear curso: " + e.getMessage());
        }


        try {
            System.out.println("Listado de curso:");
            cursoService.ObtenerCursos().forEach(curso -> {
                System.out.println(curso.getNombre() + " " );
            });
        } catch (Exception e) {
            System.out.println("Error al obtener pacientes: " + e.getMessage());
        }


        try {
            cursoService.ActualizarCurso(1, "Programación I", 2023, 26);
            System.out.println("Curso actualizado con éxito");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al actualizar curso: " + e.getMessage());
        }


        try {
            cursoService.EliminarCurso(1);
            System.out.println("Curso eliminado con éxito");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al eliminar curso: " + e.getMessage());
        }



    }
}