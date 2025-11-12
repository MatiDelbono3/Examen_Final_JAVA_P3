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
import org.hibernate.Session;


public class EstudianteDAO {
    public List<Estudiante> ObtenerEstudiantes(LocalDate edadInicio, LocalDate edadFin, String nombre) {
        try (Session session = HibernateUtils.getSession()) {

            CriteriaBuilder builder = session.getCriteriaBuilder();
            CriteriaQuery<Estudiante> query = builder.createQuery(Estudiante.class);
            Root<Estudiante> root = query.from(Estudiante.class);

            List<jakarta.persistence.criteria.Predicate> predicates = new ArrayList<>();

            // Fecha criteria
            if (edadInicio != null && edadFin != null) {
                predicates.add(builder.between(root.get("edad"), edadInicio, edadFin));
            } else if (edadInicio != null) {
                predicates.add(builder.equal(root.get("edad"), edadInicio));
            }

            // Estado criteria
            if (nombre != null && !nombre.isEmpty()) {
                predicates.add(builder.equal(root.get("estado"), nombre));
            }


            // Add where clause only if there are predicates
            if (!predicates.isEmpty()) {
                query.where(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
            }

            // Usar TypedQuery en lugar de Query
            return session.createQuery(query).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}