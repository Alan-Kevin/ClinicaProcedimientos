package com.mx.Clinica.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.Clinica.dominio.Clinica;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Service
public class ClinicaService {

    @PersistenceContext
    private EntityManager entityManager;

    // LISTAR
    public List<Clinica> listar() {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_listar_pacientes", Clinica.class);
        query.registerStoredProcedureParameter("p_cursor", void.class, ParameterMode.REF_CURSOR);
        query.execute();
        return query.getResultList();
    }

    // GUARDAR
    @Transactional
    public void guardar(Clinica c) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_guardar_paciente");
        query.registerStoredProcedureParameter("p_nombre", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_edad", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_estudio", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_diagnostico", String.class, ParameterMode.IN);

        query.setParameter("p_nombre", c.getNombre());
        query.setParameter("p_edad", c.getEdad());
        query.setParameter("p_estudio", c.getEstudio());
        query.setParameter("p_diagnostico", c.getDiagnostico());
        query.execute();
    }

    // BUSCAR POR ID
    public Clinica buscar(Integer id) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_buscar_paciente", Clinica.class);
        query.registerStoredProcedureParameter("p_id", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_cursor", void.class, ParameterMode.REF_CURSOR);
        
        query.setParameter("p_id", id);
        query.execute();
        
        List<Clinica> resultados = query.getResultList();
        return resultados.isEmpty() ? null : resultados.get(0);
    }

    // EDITAR
    @Transactional
    public void editar(Clinica c) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_editar_paciente");
        query.registerStoredProcedureParameter("p_id", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_nombre", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_edad", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_estudio", String.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("p_diagnostico", String.class, ParameterMode.IN);

        query.setParameter("p_id", c.getIdPaciente());
        query.setParameter("p_nombre", c.getNombre());
        query.setParameter("p_edad", c.getEdad());
        query.setParameter("p_estudio", c.getEstudio());
        query.setParameter("p_diagnostico", c.getDiagnostico());
        query.execute();
    }

    // ELIMINAR
    @Transactional
    public void eliminar(Integer id) {
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("sp_eliminar_paciente");
        query.registerStoredProcedureParameter("p_id", Integer.class, ParameterMode.IN);
        query.setParameter("p_id", id);
        query.execute();
    }
}