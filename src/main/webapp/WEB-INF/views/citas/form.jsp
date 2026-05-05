<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags"%>

<!DOCTYPE html>
<html>
<head>
    <title>Formulario Cita</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="container mt-5">

<h2>📝 Formulario de Cita</h2>

<form action="${cita.consultaId != null ? '/citas/edit/' += cita.consultaId : '/citas/new'}" method="post">

    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>

    <!-- ADMIN -->
    <sec:authorize access="hasAuthority('ROLE_ADMINISTRADOR')">

        <div class="mb-3">
            <label>Nombre Paciente</label>
            <input type="text" class="form-control" name="nombrePaciente"
                   value="${cita.nombrePaciente}" maxlength="40" required>
        </div>

        <div class="mb-3">
            <label>Motivo</label>
            <input type="text" class="form-control" name="motivoConsulta"
                   value="${cita.motivoConsulta}" maxlength="100" required>
        </div>

        <div class="mb-3">
            <label>Consultorio</label>
            <input type="number" class="form-control" name="numeroConsultorio"
                   value="${cita.numeroConsultorio}" required>
        </div>

        <div class="mb-3">
            <label>Médico</label>
            <select class="form-control" name="medicoId">
                <c:forEach var="medico" items="${medicos}">
                    <option value="${medico.medicoId}">
                        ${medico.nombre} ${medico.apellido}
                    </option>
                </c:forEach>
            </select>
        </div>

    </sec:authorize>

    <!-- PACIENTE -->
    <sec:authorize access="hasAuthority('ROLE_PACIENTE')">
        <div class="alert alert-info">
            Solo puedes modificar el horario
        </div>
    </sec:authorize>

    <div class="mb-3">
        <label>Hora Inicio</label>
        <input type="time" class="form-control" name="horarioInicio"
               value="${cita.horarioInicio}" required>
    </div>

    <div class="mb-3">
        <label>Hora Fin</label>
        <input type="time" class="form-control" name="horarioFin"
               value="${cita.horarioFin}" required>
    </div>

    <button class="btn btn-success">Guardar</button>
    <a href="/" class="btn btn-secondary">Cancelar</a>

</form>

</body>
</html>