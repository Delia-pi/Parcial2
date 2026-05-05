<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags"%>

<!DOCTYPE html>
<html>
<head>
    <title>Citas</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="container mt-5">

<div class="d-flex justify-content-between mb-4">
    <h2>📅 Lista de Citas</h2>

    <div>
        <sec:authorize access="hasAuthority('ROLE_ADMINISTRADOR')">
            <a href="/citas/new" class="btn btn-success">Nueva Cita</a>
        </sec:authorize>

        <form action="/logout" method="post" class="d-inline">
            <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <button class="btn btn-danger">Cerrar sesión</button>
        </form>
    </div>
</div>

<table class="table table-bordered table-striped">
    <thead class="table-dark">
        <tr>
            <th>Paciente</th>
            <th>Motivo</th>
            <th>Consultorio</th>
            <th>Inicio</th>
            <th>Fin</th>
            <th>Médico</th>
            <th>Acciones</th>
        </tr>
    </thead>

    <tbody>
        <c:forEach var="cita" items="${citas}">
            <tr>
                <td>${cita.nombrePaciente}</td>
                <td>${cita.motivoConsulta}</td>
                <td>${cita.numeroConsultorio}</td>
                <td>${cita.horarioInicio}</td>
                <td>${cita.horarioFin}</td>
                <td>${cita.medico.nombre} ${cita.medico.apellido}</td>

                <td>

                    <!-- ADMIN -->
                    <sec:authorize access="hasAuthority('ROLE_ADMINISTRADOR')">
                        <a href="/citas/edit/${cita.consultaId}" class="btn btn-warning btn-sm">Editar</a>
                        <a href="/citas/delete/${cita.consultaId}" class="btn btn-danger btn-sm">Eliminar</a>
                    </sec:authorize>

                    <!-- PACIENTE -->
                    <sec:authorize access="hasAuthority('ROLE_PACIENTE')">
                        <a href="/citas/edit/${cita.consultaId}" class="btn btn-primary btn-sm">
                            Editar horario
                        </a>
                    </sec:authorize>

                </td>
            </tr>
        </c:forEach>
    </tbody>
</table>

</body>
</html>