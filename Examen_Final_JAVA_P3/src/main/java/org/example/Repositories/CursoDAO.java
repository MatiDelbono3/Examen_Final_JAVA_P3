package org.example.Repositories;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.time.LocalDate;

import org.example.Connections.HibernateUtils;
import org.example.DTO.Estudiante;
import org.example.DTO.Curso;
import org.hibernate.Session;




public class CursoDAO {
    public void CrearCurso(Curso curso) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            session.save(curso);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Curso> ObtenerCursos() {
        try (Session session = HibernateUtils.getSession()) {
            CriteriaBuilder builder =  session.getCriteriaBuilder();
            CriteriaQuery<Curso> criteria = builder.createQuery(Curso.class);
            Root<Curso> root = criteria.from(Curso.class);
            criteria.select(root);
            return session.createQuery(criteria).getResultList();
        }
    }

    public void ActualizarCurso(Integer idCurso, String nombre, Integer anio, Integer cuposDisponibles) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            Curso curso = session.get(Curso.class, idCurso);
            if (curso != null) {
                curso.setNombre(nombre);
                curso.setAnio(anio);
                curso.setCuposDisponibles(cuposDisponibles);
                session.update(curso);
                session.getTransaction().commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void EliminarCurso(Integer idCurso) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            Curso curso = session.get(Curso.class, idCurso);
            if (curso != null) {
                session.delete(curso);
                session.getTransaction().commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}