package org.example.Services;

import java.util.List;

import org.example.DTO.Curso;
import org.example.Repositories.CursoDAO;

public class CursoService {

    private CursoDAO cursoDAO;

    public  CursoService( CursoDAO cursoDAO)
    {
        this.cursoDAO = cursoDAO;
    }


    public void CrearCurso(Curso curso) {

        if (curso.getNombre() == null || curso.getNombre().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (curso.getAnio() <2000) {
            throw new IllegalArgumentException("El curso no es valido");
        }
        if (curso.getCuposDisponibles() <0) {
            throw new IllegalArgumentException("No hay cupos disponibles");
        }

        cursoDAO.CrearCurso(curso);
    }

    public List<Curso> ObtenerCursos() {
        return cursoDAO.ObtenerCursos();
    }

    public void ActualizarCurso(Integer idCurso, String nombre, Integer Anio, Integer cuposDisponibles) {

        if (idCurso == null || idCurso <= 0) {
            throw new IllegalArgumentException("ID de paciente no válido");
        }


        if (nombre == null || nombre.isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (Anio == null) {
            throw new IllegalArgumentException("El anio  es obligatorio");
        }
        if (cuposDisponibles == null ) {
            throw new IllegalArgumentException("El cupo es un campo obligatorio");
        }


        cursoDAO.ActualizarCurso(idCurso, nombre, Anio, cuposDisponibles);
    }

    public void EliminarCurso(Integer idCurso) {
        if (idCurso == null || idCurso <= 0) {
            throw new IllegalArgumentException("ID de paciente no válido");
        }

        cursoDAO.EliminarCurso(idCurso);
    }
}