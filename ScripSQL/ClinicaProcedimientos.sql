-- Creación de la tabla
CREATE TABLE clinica (
    id_paciente NUMBER PRIMARY KEY,
    nombre VARCHAR2(100) NOT NULL,
    edad NUMBER,
    estudio VARCHAR2(100), -- Ejemplo: Radiografía, Sangre, etc.
    diagnostico VARCHAR2(255)
);

CREATE SEQUENCE seq_clinica START WITH 1 INCREMENT BY 1;

--guardar
CREATE OR REPLACE PROCEDURE sp_guardar_paciente (
    p_nombre IN VARCHAR2,
    p_edad IN NUMBER,
    p_estudio IN VARCHAR2,
    p_diagnostico IN VARCHAR2
) AS
BEGIN
    INSERT INTO clinica (id_paciente, nombre, edad, estudio, diagnostico)
    VALUES (seq_clinica.NEXTVAL, p_nombre, p_edad, p_estudio, p_diagnostico);
    COMMIT;
END;
/

--listar
CREATE OR REPLACE PROCEDURE sp_listar_pacientes (
    p_cursor OUT SYS_REFCURSOR
) AS
BEGIN
    OPEN p_cursor FOR
    SELECT * FROM clinica ORDER BY id_paciente DESC;
END;
/

--BuscarID
CREATE OR REPLACE PROCEDURE sp_buscar_paciente (
    p_id IN NUMBER,
    p_cursor OUT SYS_REFCURSOR
) AS
BEGIN
    OPEN p_cursor FOR
    SELECT * FROM clinica WHERE id_paciente = p_id;
END;
/

--Editar
CREATE OR REPLACE PROCEDURE sp_editar_paciente (
    p_id IN NUMBER,
    p_nombre IN VARCHAR2,
    p_edad IN NUMBER,
    p_estudio IN VARCHAR2,
    p_diagnostico IN VARCHAR2
) AS
BEGIN
    UPDATE clinica 
    SET nombre = p_nombre,
        edad = p_edad,
        estudio = p_estudio,
        diagnostico = p_diagnostico
    WHERE id_paciente = p_id;
    COMMIT;
END;
/

--Eliminar
CREATE OR REPLACE PROCEDURE sp_eliminar_paciente (
    p_id IN NUMBER
) AS
BEGIN
    DELETE FROM clinica WHERE id_paciente = p_id;
    COMMIT;
END;
/